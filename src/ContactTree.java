public class ContactTree {
    private TreeNode root;
    private int nodeCount;
    private int visitedCountForSearch;

    public ContactTree() {
        this.root = null;
        this.nodeCount = 0;
        this.visitedCountForSearch = 0;
    }

    public boolean insert(Contact contact) {
        if (contact == null) {
            return false;
        }
        int countBeforeInsert = nodeCount;
        root = insertRecursive(root, contact);
        return nodeCount > countBeforeInsert;
    }

    private TreeNode insertRecursive(TreeNode currentNode, Contact contact) {
        if (currentNode == null) {
            nodeCount++;
            return new TreeNode(contact);
        }

        int comparison = contact.getName().compareTo(currentNode.contact.getName());
        if (comparison < 0) {
            currentNode.left = insertRecursive(currentNode.left, contact);
        } else if (comparison > 0) {
            currentNode.right = insertRecursive(currentNode.right, contact);
        }
        return currentNode;
    }

    public Contact find(String name) {
        if (name == null) {
            System.out.println("Arama (" + name + ") -> Bakilan dugum sayisi: 0");
            return null;
        }
        visitedCountForSearch = 0;
        Contact foundContact = findRecursive(root, name);
        System.out.println("Arama (" + name + ") -> Bakilan dugum sayisi: " + visitedCountForSearch);
        return foundContact;
    }

    private Contact findRecursive(TreeNode currentNode, String name) {
        if (currentNode == null) {
            return null;
        }
        visitedCountForSearch++;

        int comparison = name.compareTo(currentNode.contact.getName());
        if (comparison == 0) {
            return currentNode.contact;
        } else if (comparison < 0) {
            return findRecursive(currentNode.left, name);
        } else {
            return findRecursive(currentNode.right, name);
        }
    }

    public boolean delete(String name) {
        if (name == null || root == null) {
            return false;
        }
        int countBeforeDelete = nodeCount;
        root = deleteRecursive(root, name);
        return nodeCount < countBeforeDelete;
    }

    private TreeNode deleteRecursive(TreeNode currentNode, String name) {
        if (currentNode == null) {
            return null;
        }

        int comparison = name.compareTo(currentNode.contact.getName());
        if (comparison < 0) {
            currentNode.left = deleteRecursive(currentNode.left, name);
        } else if (comparison > 0) {
            currentNode.right = deleteRecursive(currentNode.right, name);
        } else {
            nodeCount--;

            if (currentNode.left == null && currentNode.right == null) {
                return null;
            }
            if (currentNode.left == null) {
                return currentNode.right;
            }
            if (currentNode.right == null) {
                return currentNode.left;
            }

            TreeNode successorNode = findMinNode(currentNode.right);
            currentNode.contact = successorNode.contact;
            currentNode.right = deleteSuccessorRecursive(currentNode.right, successorNode.contact.getName());
        }
        return currentNode;
    }

    private TreeNode deleteSuccessorRecursive(TreeNode currentNode, String successorName) {
        if (currentNode == null) {
            return null;
        }
        int comparison = successorName.compareTo(currentNode.contact.getName());
        if (comparison < 0) {
            currentNode.left = deleteSuccessorRecursive(currentNode.left, successorName);
        } else if (comparison > 0) {
            currentNode.right = deleteSuccessorRecursive(currentNode.right, successorName);
        } else {
            if (currentNode.left == null) {
                return currentNode.right;
            }
            if (currentNode.right == null) {
                return currentNode.left;
            }
            TreeNode nextMin = findMinNode(currentNode.right);
            currentNode.contact = nextMin.contact;
            currentNode.right = deleteSuccessorRecursive(currentNode.right, nextMin.contact.getName());
        }
        return currentNode;
    }

    private TreeNode findMinNode(TreeNode currentNode) {
        while (currentNode != null && currentNode.left != null) {
            currentNode = currentNode.left;
        }
        return currentNode;
    }

    public void printInOrder() {
        printInOrderRecursive(root);
    }

    private void printInOrderRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return;
        }
        printInOrderRecursive(currentNode.left);
        System.out.println(currentNode.contact);
        printInOrderRecursive(currentNode.right);
    }

    public void printPreOrder() {
        printPreOrderRecursive(root);
    }

    private void printPreOrderRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return;
        }
        System.out.println(currentNode.contact);
        printPreOrderRecursive(currentNode.left);
        printPreOrderRecursive(currentNode.right);
    }

    public int size() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return 0;
        }
        return 1 + countNodesRecursive(currentNode.left) + countNodesRecursive(currentNode.right);
    }

    public int height() {
        return calculateHeightRecursive(root);
    }

    private int calculateHeightRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return -1;
        }
        int leftHeight = calculateHeightRecursive(currentNode.left);
        int rightHeight = calculateHeightRecursive(currentNode.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void printByPrefix(String prefix) {
        if (prefix == null) {
            return;
        }
        printByPrefixRecursive(root, prefix);
    }

    private void printByPrefixRecursive(TreeNode currentNode, String prefix) {
        if (currentNode == null) {
            return;
        }
        printByPrefixRecursive(currentNode.left, prefix);
        if (currentNode.contact.getName().startsWith(prefix)) {
            System.out.println(currentNode.contact);
        }
        printByPrefixRecursive(currentNode.right, prefix);
    }
}