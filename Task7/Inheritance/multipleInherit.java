
interface Worker {
    void work();
}

interface Managerial {
    void manage();
}

class TeamLeader implements Worker, Managerial {
    public void work() {
        System.out.println("TeamLeader is working on the project.");
    }

    public void manage() {
        System.out.println("TeamLeader is managing the team.");
    }
}

public class Main {
    public static void main(String[] args) {
        TeamLeader leader = new TeamLeader();
        
        leader.work();
        leader.manage();
    }
}

