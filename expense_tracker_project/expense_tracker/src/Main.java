import dao.ExpenseDAO;
import model.Expense;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseDAO dao = new ExpenseDAO();

        while(true){
            System.out.println("\n==== Personal Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View by Category");
            System.out.println("4. Monthly Summary");
            System.out.println("5. Delete Expense");
            System.out.println("6. Update Expense");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int c = sc.nextInt(); sc.nextLine();

            if(c==1){
                System.out.print("Amount: ");
                double amt=sc.nextDouble(); sc.nextLine();
                System.out.print("Category: ");
                String cat=sc.nextLine();
                System.out.print("Date YYYY-MM-DD: ");
                String date=sc.nextLine();
                System.out.print("Note: ");
                String note=sc.nextLine();
                dao.addExpense(new Expense(amt,cat,date,note));
            }
            else if(c==2){ dao.viewAllExpenses(); }
            else if(c==3){
                System.out.print("Category: "); 
                dao.viewByCategory(sc.nextLine());
            }
            else if(c==4){ dao.monthlySummary(); }
            else if(c==5){
                System.out.print("ID: "); 
                dao.deleteExpense(sc.nextInt());
            }
            else if(c==6){
                System.out.print("ID: "); 
                int id=sc.nextInt(); sc.nextLine();
                System.out.print("New Amount: "); 
                double a=sc.nextDouble(); sc.nextLine();
                System.out.print("New Category: "); 
                String nc=sc.nextLine();
                System.out.print("New Date: "); 
                String nd=sc.nextLine();
                System.out.print("New Note: "); 
                String nn=sc.nextLine();
                dao.updateExpense(id,a,nc,nd,nn);
            }
            else break;
        }
    }
}
