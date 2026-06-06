package seg3x02.converter

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam


@Controller
class WebController {
 @ModelAttribute
 fun addAttributes(model: Model) {
  model.addAttribute("error", "")
  model.addAttribute("add", "")
  model.addAttribute("sub", "")
     model.addAttribute("mul", "")
     model.addAttribute("divi", "")
     model.addAttribute("result", "")
     model.addAttribute("number1", "")
     model.addAttribute("number2", "")
 }


 @RequestMapping("/")
 fun home(): String {
  return "home"
 }

 @GetMapping(value = ["/calculator"])
 fun doCalc(
  @RequestParam(value = "number1", required = false) number1: String,
  @RequestParam(value = "number2", required = false) number2: String,
  @RequestParam(value = "operation", required = false) operation: String,
  model: Model
 ): String {
  var num1Val: Double
  var num2Val: Double
  var result: Double
  result = 0.0

  try{
      num1Val = number1.toDouble()
      num2Val = number2.toDouble()
      model.addAttribute("number1", number1)
      model.addAttribute("number2", number2)
      if (arrayOf("add","sub","mul","divi").contains(operation)) {
        when (operation) {
         "add" ->
             result = num1Val + num2Val
         "sub" ->
             result = num1Val - num2Val
         "mul" ->
             result = num1Val * num2Val
         "divi" ->
             if (num2Val == 0.0) {
                 model.addAttribute("error", "DivisionByZeroError")
             } else {
                 result = num1Val / num2Val

             } }
          model.addAttribute("result", if (result.toInt().toDouble()==result) result.toInt() else result)
      } else {
             model.addAttribute("error", "OperationFormatError")
      }

  } catch (exp: NumberFormatException) {
     model.addAttribute("error", String.format("InputError",operation))
 }

return "home"
}
}
