class BSTNode {
    Student data;
    BSTNode left, right;

    public BSTNode(Student data) {
        this.data = data;
        left = right = null;
    }
}

public class StudentBST {
    BSTNode root;

    public void insert(Student s) {
        root = insertRec(root, s);
    }

    private BSTNode insertRec(BSTNode root, Student s) {
        if (root == null) return new BSTNode(s);
        if (s.id < root.data.id) root.left = insertRec(root.left, s);
        else root.right = insertRec(root.right, s);
        return root;
    }

    public Student search(int id) {
        BSTNode res = searchRec(root, id);
        return res != null ? res.data : null;
    }

    private BSTNode searchRec(BSTNode root, int id) {
        if (root == null || root.data.id == id) return root;
        if (id < root.data.id) return searchRec(root.left, id);
        return searchRec(root.right, id);
    }
}

