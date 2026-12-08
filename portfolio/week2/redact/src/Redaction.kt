// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string
fun redact(input: String, redactText: String, characterUsed: Char = 'X'): String {
    // convert characterUsed to a string as repeat() is defined for strings
    return input.replace(redactText, characterUsed.toString().repeat(redactText.length))
}