public class EstrategiaNormal implements EstrategiaActualitzacio {
  @Override
  public void actualitzar(Article article) {
    article.diesPerVendre--;

    if (article.qualitat > 0) {
      article.qualitat--;
    }
    if (article.diesPerVendre < 0 && article.qualitat > 0) {
      article.qualitat--;
    }
  }
}