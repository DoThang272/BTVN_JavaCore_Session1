void main(){
    Scanner sc = new Scanner(System.in);
    int firstNumber, secondNumber;
    System.out.println("Nhập 2 số nguyên bất kì: ");
    firstNumber = sc.nextInt();
    secondNumber = sc.nextInt();
    System.out.printf("Tổng: %d\n", firstNumber+ secondNumber);
    System.out.printf("Hiệu: %d\n" ,firstNumber - secondNumber);
    System.out.printf("Tích: %d\n", firstNumber *secondNumber);
    System.out.printf("Thương: %.2f\n" ,(float) firstNumber / secondNumber);
    System.out.printf("Phần dư: %.2f" ,(float) firstNumber %secondNumber);

}