// Hacker mewarisi Agent dan mengimplementasikan Hackable
public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Override ultimate skill
    @Override
    public void ultimateSkill() {
        System.out.println("Menyebarkan Virus EMP!");
    }

    // Override method interface
    @Override
    public void bypassFirewall() {
        System.out.println("Firewall jebol dalam 3 detik.");
    }
}