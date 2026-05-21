void main(String[] args) {
    Scanner leia = new Scanner(System.in).useLocale(Locale.US);

    System.out.println("Digite o número da conta: ");
    int numero = leia.nextInt();

    System.out.println("Digite a agência: ");
    int agencia = leia.nextInt();
    leia.nextLine(); //limpando o buffer do scanner


    System.out.println("Digite o nome do titular: ");
    String nomeTitular = leia.nextLine();

    System.out.println("Digite o saldo: ");
    double saldo = leia.nextDouble();

    System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %d, conta %d e seu saldo R$%.2f já está disponível para saque.", nomeTitular, agencia, numero, saldo);

}
