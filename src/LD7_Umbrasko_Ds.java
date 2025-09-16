import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

class Node {
	public int data;
	public Node right, left;

	Node(int Data) {
		data = Data;
		right = null;
		left = null;
	}
}

public class LD7_Umbrasko_Ds {

	static void showLNR(Node root) {
		if (root == null) {
			return;
		}
		showLNR(root.left);
		System.out.format("%4d ", root.data);
		showLNR(root.right);
	}

	static void showLRN(Node root) {
		if (root == null) {
			return;
		}
		showLRN(root.left);
		showLRN(root.right);
		System.out.format("%4d ", root.data);
	}

	static void showNLR(Node root) {
		if (root == null) {
			return;
		}
		System.out.format("%4d ", root.data);
		showNLR(root.left);
		showNLR(root.right);
	}

	static int count(Node root) {
		if (root == null) {
			return 0;
		}
		return 1 + count(root.left) + count(root.right);
	}

	static int leafsCount(Node root) {
		if (root == null) {
			return 0;
		}
		if (root.left == null && root.right == null) {
			return 1;
		} else {
			return leafsCount(root.left) + leafsCount(root.right);
		}
	}

	static Node clearTree(Node root) {
		return root = null;
	}

	static int height(Node root) {
		if (root == null) {
			return 0;
		}

		int left = height(root.left);
		int right = height(root.right);

		if (left > right) {
			return (left + 1);
		} else {
			return (right + 1);
		}
	}

	static int min(Node root) {
		if (root == null) {
			return 0;
		}

		int minValue = root.data;

		if (root.left != null) {
			int minLeft = min(root.left);
			if (minValue > minLeft) {
				minValue = minLeft;
			}
		}
		if (root.right != null) {
			int minRight = min(root.right);
			if (minValue > minRight) {
				minValue = minRight;
			}
		}
		return minValue;
	}

	static int max(Node root) {
		if (root == null) {
			return 0;
		}

		int maxValue = root.data;

		if (root.left != null) {
			int maxLeft = max(root.left);
			if (maxValue < maxLeft) {
				maxValue = maxLeft;
			}
		}
		if (root.right != null) {
			int maxRight = max(root.right);
			if (maxValue < maxRight) {
				maxValue = maxRight;
			}
		}
		return maxValue;
	}

	static boolean isSorted(Node root, int min, int max) {
		if (root == null) {
			return true;
		}

		if (root.data < min || root.data > max) {
			return false;
		}

		return isSorted(root.left, min, root.data - 1) && isSorted(root.right, root.data + 1, max);
	}

	static boolean isBalanced(Node root) {
		if (root == null) {
			return true;
		}

		int left = height(root.left);
		int right = height(root.right);
		if (Math.abs(left - right) <= 1 && isBalanced(root.left) && isBalanced(root.right)) {
			return true;
		}
		return false;
	}

	static Node addSorted(Node root, int data) {
		if (root == null) {
			return new Node(data);
		}
		if (root.data > data) {
			root.left = addSorted(root.left, data);
		} else {
			root.right = addSorted(root.right, data);
		}
		return root;
	}

	static Node addBalanced(Node root, int data) {
		if (root == null) {
			return new Node(data);
		}
		if (count(root.left) < count(root.right)) {
			root.left = addBalanced(root.left, data);
		} else {
			root.right = addBalanced(root.right, data);
		}
		return root;
	}

	static Node readSorted(Node root, String fileName) {
		FileReader fRead = null;
		try {
			fRead = new FileReader("../LD7_Umbrasko_Ds/" + fileName + ".txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		Scanner file = new Scanner(fRead);
		while (file.hasNextInt()) {
			int data = file.nextInt();
			root = addSorted(root, data);
		}
		file.close();
		return root;
	}

	static Node readBalanced(Node root, String fileName) {
		FileReader fRead = null;
		try {
			fRead = new FileReader("../LD7_Umbrasko_Ds/" + fileName + ".txt");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		Scanner file = new Scanner(fRead);
		while (file.hasNextInt()) {
			int data = file.nextInt();
			root = addBalanced(root, data);
		}
		file.close();
		return root;
	}

	static void showTree(Node root, int space, int height) {
		if (root == null) {
			return;
		}
		space += height;

		showTree(root.right, space, height);
		System.out.println();

		for (int i = height; i < space; i++) {
			System.out.print(' ');
		}

		System.out.print(root.data);
		System.out.println();
		showTree(root.left, space, height);
	}

	static void userInterface(Scanner sc, Node tree) {
		int choose, newNumber, count, leafsCount, height, min, max;
		boolean sorted, balanced;
		String fileName;
		do {
			System.out.println("--------------------------");
			System.out.println("Press 1 to add number in sorted tree");
			System.out.println("Press 2 to add number in balanced tree");
			System.out.println("Press 3 to clear tree");
			System.out.println("Press 4 to show tree statistic");
			System.out.println("Press 5 to read numbers from file for sorted tree");
			System.out.println("Press 6 to read numbers from file for balanced tree");
			System.out.println("Press 7 to LNR, LRN, NLR");
			System.out.println("Press 8 to show tree");
			System.out.println("Press 0 to exit");
			System.out.print("Select : ");
			choose = sc.nextInt();
			System.out.println("--------------------------");
			switch (choose) {
			case 1:
				System.out.print("write number to add in tree : ");
				newNumber = sc.nextInt();
				tree = addSorted(tree, newNumber);
				break;
			case 2:
				System.out.print("write number to add in tree : ");
				newNumber = sc.nextInt();
				tree = addBalanced(tree, newNumber);
				break;
			case 3:
				tree = clearTree(tree);
				System.out.println("Tree is cleared!");
				break;
			case 4:
				count = count(tree);
				leafsCount = leafsCount(tree);
				height = height(tree);
				min = min(tree);
				max = max(tree);
				sorted = isSorted(tree, min, max);
				balanced = isBalanced(tree);
				System.out.println("Nodes : " + count);
				System.out.println("Leafs : " + leafsCount);
				System.out.println("Height : " + height);
				System.out.println("Min value : " + min);
				System.out.println("Max value : " + max);
				if (sorted) {
					System.out.println("Sorted : yes");
				} else {
					System.out.println("Sorted : no");
				}
				if (balanced) {
					System.out.println("Balanced : yes");
				} else {
					System.out.println("Balanced : no");
				}
				break;
			case 5:
				System.out.print("Write file name : ");
				fileName = sc.next();
				tree = readSorted(tree, fileName);
				System.out.println("Numbers for sorted tree are added!");
				break;
			case 6:
				System.out.print("Write file name : ");
				fileName = sc.next();
				tree = readBalanced(tree, fileName);
				System.out.println("Numbers for balanced tree are added");
				break;
			case 7:
				System.out.print("LNR : ");
				showLNR(tree);
				System.out.println();
				System.out.print("LRN : ");
				showLRN(tree);
				System.out.println();
				System.out.print("NLR : ");
				showNLR(tree);
				System.out.println();
				break;
			case 8:
				showTree(tree, 0, 10);
				System.out.println();
				break;
			case 0:
				return;
			}

		} while (choose != 0);
	}

	public static void main(String[] args) {
		Node tree = null;
		Scanner sc = new Scanner(System.in);
		userInterface(sc, tree);
		sc.close();
	}

}
