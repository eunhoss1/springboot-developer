package me.spark.springDeveloper;

import com.fasterxml.jackson.databind.ObjectMapper;
import me.spark.springDeveloper.dao.Article;
import me.spark.springDeveloper.dto.AddArticleRequest;
import me.spark.springDeveloper.dto.UpdateArticleRequest;
import me.spark.springDeveloper.repository.BlogRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static java.nio.file.Files.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.containsString;

@SpringBootTest
@AutoConfigureMockMvc
public class BlogApiControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    private BlogRepository blogRepository;

    @BeforeEach
    void clean() {
        blogRepository.deleteAll();
    }

    @DisplayName("addArticle: 블로그 글 추가에 성공한다.")
    @Test
    public void addArticle() throws Exception {
        final String url = "/api/articles";
        final String title = "테스트";
        final String content = "블로그 글 첫번째 입니다.";
        final AddArticleRequest request = new AddArticleRequest(title, content);

        ResultActions result = mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        result.andExpect(status().isCreated());

        List<Article> articles = blogRepository.findAll();
        Assertions.assertThat(articles).hasSize(1);
        Assertions.assertThat(articles.get(0).getTitle()).isEqualTo(title);
        Assertions.assertThat(articles.get(0).getContent()).isEqualTo(content);
    }

    @DisplayName("findAllArticles: 블로그 글 조회에 성공한다.")
    @Test
    public void findAllArticles() throws Exception {
        // given
        final String url = "/api/articles";
        final String title = "제목1";
        final String content = "내용1";

        blogRepository.save(Article.builder()
                .title(title)
                .content(content)
                .build());

        // when
        ResultActions result = mockMvc.perform(get(url)
                .accept(MediaType.APPLICATION_JSON));

        // then
        result.andExpect(status().isOk())
                .andExpect(content().string(containsString(title)))
                .andExpect(content().string(containsString(content)));
    }

    @DisplayName(" findArticle: 블로그 글 조회에 성공한다.")
    @Test
    public void findArticle() throws Exception {
        // given (데이터 준비: 블로그 글 하나 생성
        final String title = "제목";
        final String content = "내용";

        Article savedArticle = blogRepository.save(
                Article.builder().title(title).content(content).build()
        );
        // when (실행: 위에서 생성된 블고그 글을 조회)
        final String url = "/api/articles/" + savedArticle.getId();

        // then (검증: status가 200이고 조회한 블로그 제목과 내용이 위에서 삽입한 그것과 동일한 지 확인)
        mockMvc.perform(get(url))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value(title))
                .andExpect(jsonPath("$.content").value(content));
    }

    @DisplayName("deleteArticle: 블로그 글 삭제에 성공한다")
    @Test
    public void deleteArticle() throws Exception {
        final String url = "/api/articles/{id}";
        final String title = "4월 16일";
        final String content = "백엔드프로그래밍(ii) 수업";
        Article save = blogRepository.save(Article.builder().title(title).content(content).build());

        mockMvc.perform(delete(url, save.getId())).andExpect(status().isOk());

        List<Article> articles = blogRepository.findAll();
        Assertions.assertThat(articles).isEmpty();
    }




    @DisplayName("updateArticle: 블로그 글 수정에 성공한다")
    @Test
    public void updateArticle() throws Exception {
        final String url = "/api/articles/{id}";
        final String title = "Junit에서 제목 변경";
        final String content = "Junit에서 내용 변경";
        Article savedArticle = blogRepository.save(Article.builder().title(title).content(content).build());
   
        final String newTitle= "Junit에서 제목 변경";
        final String newContent = "Junit에서 내용 변경";
        UpdateArticleRequest rquest = new UpdateArticleRequest(newTitle, newContent);

        ResultActions result = mockMvc.perform(put(url, savedArticle.getId()).
                contentType(MediaType.APPLICATION_JSON_VALUE).
                content(objectMapper.writeValueAsString(request())));

        result.andExpect(status().isOk());
        Article article = blogRepository.findById(savedArticle.getId()).get();
        Assertions.assertThat(article.getTitle()).isEqualTo(newTitle);
        Assertions.assertThat(article.getTitle()).isEqualTo(newContent);

    }
}