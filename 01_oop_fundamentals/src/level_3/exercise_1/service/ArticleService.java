package level_3.exercise_1.service;

import level_3.exercise_1.model.article.Article;
import level_3.exercise_1.repositori.EditorRepository;

import java.math.BigDecimal;
import java.util.List;

public class ArticleService {


    private final EditorRepository editorRepository;

    public ArticleService(EditorRepository editorRepository){
        this.editorRepository = editorRepository;
    }

    public boolean addArticleToEditor(){

    }

    public boolean deleteArticle(){

    }

    public List<Article> showAllEditorArticles(){

    }

    public int showArticleScore(String headline){

    }

    public BigDecimal showArticlePrice(String headline){

    }
}
