// Abstract class sebagai parent semua agent
public abstract class Agent {

    protected String name;
    private int hp;

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        // Jika HP <= 0 maka throw custom exception
        if (hp <= 0) {
            throw new DeadAgentException(name + " telah dikalahkan!");
        }

        this.hp = hp;
    }

    // Abstract method
    public abstract void ultimateSkill();
}
