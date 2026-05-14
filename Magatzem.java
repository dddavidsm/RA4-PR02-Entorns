public class Magatzem {
  Article[] articles;

  public Magatzem(Article[] articles) {
    this.articles = articles;
  }

  public void actualitzarEstat() {
    for (Article article : articles) {
      EstrategiaActualitzacio estrategia = ArticleFactory.obtenirEstrategia(article.nom);
      estrategia.actualitzar(article);
    }
  }
}