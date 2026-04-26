public interface Visitor {
  public abstract void visitDirectory(Directory directory);
  public abstract void visitFile(File file);
  public abstract void visitLink(Link link);
  public abstract void visitSymlink(Symlink symlink);

}
