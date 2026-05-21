public class GuildMain {

    public static void main(String[] args) {

        // Upcasting object ke dalam array Agent
        Agent[] agents = {
                new Hacker("CyberX", 100),
                new Cyborg("TitanCore", 150)
        };

        // Loop semua agent
        for (Agent agent : agents) {

            System.out.println("Nama Agent : " + agent.name);

            // Menjalankan ultimate skill
            agent.ultimateSkill();

            // Mengecek apakah object implement Hackable
            if (agent instanceof Hackable) {

                // Downcasting ke Hackable
                Hackable hacker = (Hackable) agent;

                // Menjalankan bypass firewall
                hacker.bypassFirewall();
            }

            System.out.println("-----------------------");
        }

        // Try Catch untuk menangkap custom exception
        try {

            System.out.println("=== Simulasi Pertempuran ===");

            agents[0].setHp(40);
            System.out.println("HP CyberX : " + agents[0].getHp());

            // HP dibuat minus untuk trigger exception
            agents[0].setHp(-50);

        } catch (DeadAgentException e) {

            System.out.println("Exception Tertangkap : " + e.getMessage());
        }

        System.out.println("Program selesai tanpa error.");
    }
}