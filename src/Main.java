import entities.Contract;
import entities.Installment;
import services.ContractService;
import services.PaypalService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws ParseException {

    Scanner sc = new Scanner(System.in);
    Locale.setDefault(Locale.US);
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    System.out.println("Entre os dados do contrato: ");
    System.out.print("Número: ");
    int number = sc.nextInt();
    System.out.print("Data (dd/MM/yyyy): ");
    LocalDate date = LocalDate.parse(sc.next(),fmt);
    System.out.print("Valor do contrato: ");
    double value = sc.nextDouble();

    Contract contract = new Contract(number,date,value);

    System.out.println("Entre com o número de parcelas: ");
    int n = sc.nextInt();

    ContractService contractService = new ContractService(new PaypalService());

    contractService.processContract(contract,n);

    System.out.println("Parcelas: ");
    for(Installment installment : contract.getInstallments()){
        System.out.println(installment);
    }

    sc.close();
}
