import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Towers of Hanoi Problem Solver using OOP with good encapsulation
 * Support any number of disks starting on leftmost ("A") post
 * disks numbered from 1 to number (smallest to largest)
 * Use recursion to move all disks to rightmost post ("C")
 * Provide a list of all moves used ("Disk n moved from A to B")
 * Count total moves made and terminate program if maxMovesAllowed exceeded.
 * <p>
 * Enforce invariants:
 * larger disk never put on top of smaller disk (all posts)
 * <p>
 *      TODO: complete all necessary code and documentation for a fully functioning program
 * <p>
 * NB: this code uses internal classes for Post and Move
 * This is only for ease of distribution.  In general DO NOT use inner classes in this way
 */
public class TowersOfHanoiOOP {
    public static final long MAX_MOVES_DEFAULT = 1000000;
    public static long movesMade = 0;

    private Post a;
    private Post b;
    private Post c;
    private int number;
    private long maxMovesAllowed;
    private List<Move> move;

    public TowersOfHanoiOOP(int n) {
        number = n;
        maxMovesAllowed = MAX_MOVES_DEFAULT;
        a = new Post("A");
        b = new Post("B");
        c = new Post("C");
        for (int i = n; i >= 1; i--) {
            a.add(i);
        }
        move = new ArrayList<Move>();
    }

    public List<Move> solve(long m) {
        maxMovesAllowed = m;
        makeMoves(number, a, c, b);
        return move;
    }


    /**
     * Move some number of disks from one post to another
     *
     * @param n     Number of disks to be moved from start to dest
     * @param start Post where the n disks are now
     * @param dest  Post where the n disks will end up
     * @param spare the other post
     * @post any moves made are added to the move list attribute
     * <p>
     * Recursive algorithm
     * Base case: <<fill this in>>
     * Recursive case:
     * <<fill this in carefully and completely>>
     * <p>
     * PSUEDOCODE
     * - n is the number of disks that needs to be moved
     * MoveDisks(n, start, dest, spare):
     * if n is 1 then (only 1 disk)
     * 1) Move disk from start to dest
     * else
     * 1) Move n-1 disks from start to spare using dest
     * 2) Move the biggest disk from start to dest
     * 3) Move the n-1 disk back from the spare to the dest
     * Every time a disk gets moved to a spare temporarily it goes back to the dest after the bigger disk goes to the dest
     */

    private void makeMoves(int n, Post start, Post dest, Post spare) {
        if (n == 1) {
            //TODO: create a move for the base case
            move.add(new Move(1, start, dest));
        } else {
            //TODO: implement the recursive case; HINT: there are three steps to a good solution
            //makeMoves(n - 1, start, dest, spare); WRONG
            //move.add(new Move(1, start, dest)); WRONG

            makeMoves(n - 1, start, spare, dest);
            move.add(new Move(n, start, dest)); // move largest disk to dest
            makeMoves(n - 1, spare, dest, start); // move n-1 disks from spare to dest
        }
    }

    public class Post {
        private String name;
        private Stack<Integer> post;

        public Post(String n) {
            name = n;
            post = new Stack<Integer>();
        }

        public void add(Integer i) {
            if (!post.empty() && post.peek() < i) {
                throw new IllegalArgumentException("Post " + name + " Cannot place disk " +
                        i + " on top of disk " + post.peek());
            }
            post.push(i);
        }

        public Integer pop() {
            if (post.isEmpty()) {
                return -1;
            }
            return post.pop();
        }

        public Integer peek() {
            if (post.isEmpty()) {
                return -1;
            }
            return post.peek();
        }
    }

    /**
     * Make a new move of one disk and save it in the solution list
     * The disk move is a side effect of the constructor
     * Every move is saved in the solution list
     * the disk num gets d -> the amount of disks
     * the from post is getting the post from
     * the toPost gets to
     * the move num gets the amount of moves made
     */
    public class Move {
        long moveNumber;
        int diskNumber;
        Post fromPost;
        Post toPost;

        public Move(int d, Post from, Post to) {
            int topOfFromPost;
            topOfFromPost = from.pop();
            if (!(topOfFromPost == d)) {
                throw new IllegalArgumentException("Attempt to move " + d + " from post " +
                        from.name + " but found disk " + topOfFromPost);
            } else {
                //TODO: increase number of movesMade; compare to max; throw exception if exceeded
                //add topOfFromPost disk onto Post to
                //set up private state for this new move object (all four data attributes)
                movesMade++;
                if (movesMade > maxMovesAllowed) {
                    throw new IllegalStateException("Too many moves! Exceeded limit of " + maxMovesAllowed);
                }
                to.add(topOfFromPost);
                this.diskNumber = d;
                this.fromPost = from;
                this.toPost = to;
                this.moveNumber = movesMade;

                move.add(this);  //ensure the completed move is added to the solution
            }
        }

        public String toString() {
            return "Move " + moveNumber + ": disk " + diskNumber + " from " +
                    fromPost.name + " to " + toPost.name;
        }
    }
}