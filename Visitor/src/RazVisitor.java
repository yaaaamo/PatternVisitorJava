public class RazVisitor implements Visitor {


  @Override
  public void visitDirectory(Directory directory) {
    // nothing: traversal is already handled by Directory.accept(...)
  }

  @Override
  public void visitFile(File file) {
    file.setContents("");
  }

  @Override
  public void visitLink(Link link) {
    // nothing
  }

  @Override
  public void visitSymlink(Symlink symlink) {
    // nothing
  }
}
