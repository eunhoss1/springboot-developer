package me.spark.springDeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.TestConstructor;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import java.util.Optional;


@DataJpaTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class MemberRepositoryTest {
    private final MemberRepository memberRepository;

    public MemberRepositoryTest(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Test
    @Sql("/insert-members.sql")
    void getAllMembers() {
        List<Member> members = memberRepository.findAll();
        assertThat(members.size()).isEqualTo(3);
    }

    @Test
    @Sql("/insert-members.sql")
    void getMemberById() {
        Member member = memberRepository.findById(2L).get();

        assertThat(member.getName()).isEqualTo("B");
    }


    @Test
    @Sql("/insert-members.sql")
    void getMemberByName() {
        Member member = memberRepository.findByName("C").get();
        assertThat(member.getId()).isEqualTo(3);

    }

    @DisplayName("레코드 삽입 테스트")
    @Test
    void saveMember() {
        Member member = new Member("park", "park@gmail.com");
        Member savedMember = memberRepository.save(member);


        Long id = savedMember.getId();
        Optional<Member> result = memberRepository.findById(id);
        Member member1 = result.get();
        String name = member1.getName();
        assertThat(name).isEqualTo("park");
        assertThat(memberRepository.findById(savedMember.getId()).get().getName()).isEqualTo("park");
    }

    @DisplayName("2개의 레코드를 한 번에 삽입하는 테스트")
    @Test
    void saveMembers() {
        List<Member> members = List.of(new Member("hong", "hong@gmail.com"), new Member("park", "park@gmail.com"));

        memberRepository.saveAll(members);
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    @Sql("/insert-members.sql")
    @DisplayName("레코드 삭제 테스트")
    @Test
    void deleteAll() {

        memberRepository.deleteAll();
        assertThat(memberRepository.findAll().size()).isZero();
    }

    @Sql("/inesrt-members.sql")
    @DisplayName("Update Test")
    @Test
    void update() {
        Member member = memberRepository.findById(2L).get();


        member.changeName("scpark", "scaprk@gmail.com");

        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo(member);
    }
}

