import java.util.*;

public class BrowserState {
    //tab storing its id, curr page position and pages history
    static class Tab {
        int id;
        int currPos;
        ArrayList<String> his;

        Tab(int id, int c) {
            this.id = id;
            this.currPos = c;
            this.his = new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //stores tabs
        List<Tab> tabs = new ArrayList<>();
        //used to restore tabs
        Stack<Tab> st = new Stack<>();

        // Initial tab
        Tab first = new Tab(1, -1);
        tabs.add(first);
        
        int currTab = 0;
        int currPage = -1;
        int nextId = 2;

        int N = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < N; i++) {
            String line = sc.nextLine().trim();
            String[] subs = line.split("\\s+");

            String op = subs[0];

            switch (op) {

                case "VISIT": {
                    if (tabs.isEmpty()) break;

                    String page = subs[1];
                    Tab t = tabs.get(currTab);

                    // Remove forward history
                    while (t.his.size() > t.currPos + 1) {
                        t.his.remove(t.his.size() - 1);
                    }

                    t.his.add(page);

                    t.currPos = t.his.size() - 1;
                    currPage = t.currPos;

                    break;
                }

                case "BACK": {
                    if (tabs.isEmpty()) break;

                    int b = Integer.parseInt(subs[1]);
                    Tab t = tabs.get(currTab);

                    if (t.currPos >= 0) {
                        t.currPos = Math.max(0, t.currPos - b);
                    }

                    currPage = t.currPos;

                    break;
                }

                case "FORWARD": {
                    if (tabs.isEmpty()) break;

                    int f = Integer.parseInt(subs[1]);
                    Tab t = tabs.get(currTab);

                    t.currPos = Math.min(
                        t.his.size() - 1,
                        t.currPos + f
                    );

                    currPage = t.currPos;

                    break;
                }

                case "NEW": {
                    String newP = subs[1];

                    Tab t = new Tab(nextId++, 0);
                    t.his.add(newP);

                    tabs.add(t);

                    currTab = tabs.size() - 1;
                    currPage = 0;

                    break;
                }

                case "SWITCH": {
                    if (tabs.isEmpty()) break;

                    int tabId = Integer.parseInt(subs[1]);

                    for (int j = 0; j < tabs.size(); j++) {
                        if (tabs.get(j).id == tabId) {
                            currTab = j;
                            currPage = tabs.get(j).currPos;
                            break;
                        }
                    }

                    break;
                }

                case "CLOSE": {
                    if (tabs.isEmpty()) break;

                    // Close active tab
                    Tab closed = tabs.get(currTab);
                    st.push(closed);

                    tabs.remove(currTab);

                    if (tabs.isEmpty()) {
                        currTab = -1;
                        currPage = -1;
                    } else {
                        // Largest remaining ID becomes active
                        currTab = 0;

                        for (int j = 1; j < tabs.size(); j++) {
                            if (tabs.get(j).id > tabs.get(currTab).id) {
                                currTab = j;
                            }
                        }

                        currPage = tabs.get(currTab).currPos;
                    }

                    break;
                }

                case "RESTORE": {
                    if (st.isEmpty()) break;

                    Tab t = st.pop();
                    tabs.add(t);

                    currTab = tabs.size() - 1;
                    currPage = t.currPos;

                    break;
                }
            }
        }

        if (tabs.isEmpty()) {
            System.out.println("EMPTY");
        } else {
            System.out.println(tabs.size() + " " + tabs.get(currTab).id);

            // Sort IDs in ascending order
            ArrayList<Integer> ids = new ArrayList<>();

            for (Tab t : tabs) {
                ids.add(t.id);
            }

            Collections.sort(ids);

            for (int i = 0; i < ids.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(ids.get(i));
            }

            System.out.println();
        }

        sc.close();
    }
}