class Player:
    def __init__(self, name, hp=100):
        self.name = name
        self.hp = hp
        self.max_hp = hp

    def take_damage(self, damage):
        self.hp = max(0, self.hp - damage)
        print(f"{self.name} takes {damage} damage! HP: {self.hp}/{self.max_hp}")

    def heal(self, amount):
        self.hp = min(self.max_hp, self.hp + amount)
        print(f"{self.name} heals {amount} health! HP: {self.hp}/{self.max_hp}")
        #TODO: increase self.hp by amount but never exceed max hp


    def is_alive(self):
        return self.hp > 0

hero = Player("Hero")
hero.take_damage(30)
hero.take_damage(80)
hero.heal(30)
print("Alive?", hero.is_alive())