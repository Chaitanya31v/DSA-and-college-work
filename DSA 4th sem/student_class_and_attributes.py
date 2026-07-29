class Student:
    def __init__(self, name, percentage, phone_no, team):
        self.name = name
        self.percentage = percentage
        self.phone = phone_no
        self.team = team
    
    def student_details(self):
        return f"{self.name} has {self.percentage}% and is in team {self.team}"


s1 = Student("aarav", 94.45, 2933476938, "A")

print(s1.name)
print(s1.student_details())