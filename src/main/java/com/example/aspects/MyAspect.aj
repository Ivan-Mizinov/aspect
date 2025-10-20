public aspect MyAspect {
    pointcut importantMethods(): execution(* com.example.model.Employee.getName());
    before(): importantMethods() {
        System.out.println("MyAspect before getName");
    }
}