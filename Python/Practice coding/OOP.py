from abc import ABC, abstractmethod

class AbrtractP(ABC):
    
    @abstractmethod
    def pab(self):
        pass
class Practice:

    def __init__(self, name: str, age: int):
        self.name = name
        self. age = age
        print("Besm ALAH Alrhman Alraheem")
    def  nameAge(self, name: str, age: int):
        print(self.printNameAge())
        print(f'Hellow {name} you are {age} years old')

    def printNameAge(self):
        return f'Your Name is {self.name} your age is {self.age}'
    def pab(self):
        print('in abstract method ')

class PracticeChild(Practice, AbrtractP):

    #this will be called not pab() in parent. MRO (Method Resolution Order): (PracticeChild -> PAbrtract -> Parent ....)
    def pab(self):
        print('in abstract method inside abstract class...')
    def __init__(self, childName, childAge):
        super().__init__(childName, childAge)
        self.pab()


    
pra = PracticeChild('Mohmmed', 44)
#praChild = PracticeChild('Meno', 3)
pra.nameAge('Waseen', 4)