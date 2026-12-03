def letter_grade(score):
    """Return the letter grade for a numveric score (0-100)."""
    if score >= 90:
        return "A"
    elif score >= 80:
        return "B"
    elif score >= 70:
        return "C"
    elif score >= 60:
        return "D"
    else:
        return "F"

Scores = [95, 82, 68, 58, 73]
for s in Scores:
    retvar = letter_grade(s)
    print(f"{retvar}")

