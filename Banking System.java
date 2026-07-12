package Oops;
import java.util.*;
public class Bankingsystem {

	public static void main(String[] args) {
				double[] amount=new double[100];
				String[] name=new String[100];
				long[] acc=new long[100];
				Bankingsystem b=new Bankingsystem();
			    int i=0;
			    int a;
			    do {
					System.out.println("====Banking System====");
					System.out.println("1.create account");
					System.out.println("2.Deposit Money");
				    System.out.println("3.Withdraw Money");
				    System.out.println("4.Check Balance");
				    System.out.println("5.Display All Accounts");
				    System.out.println("6.Exit");
				    System.out.println("Enter your choice:");
				    Scanner sc=new Scanner(System.in);
					a=sc.nextInt();
					switch(a) {
					  case 1:
						  System.out.println("Enter account number:");
						  acc[i]=sc.nextLong();
					      System.out.println("Enter Account Holder Name:");
						  name[i]=sc.next();
						  System.out.println("Enter Initial Balance:");
						  amount[i]=sc.nextDouble();
						  System.out.println("Account Created Successfully!");
						  i++;
						  break;
					 case 2:
						  System.out.println("Enter account number:");
						  long ac=sc.nextLong();
					      System.out.println("Enetr Amount to be Deposited:");
						  double d=sc.nextDouble();
						  for(int j=0;j<100;j++) {
							    	  if(ac==acc[j])
							    		 amount[j]+=d;
						  }
						  System.out.println("Amount Deposited Successfully!");
						  break;
				    case 3:
						  System.out.println("Enter Account Number:");
						  long c=sc.nextLong();
						  System.out.println("Enter Amount to be Withdraw:");
						  double e=sc.nextDouble();
						         for(int j=0;j<100;j++) {
						    	  if(c==acc[j]) {
						    		  if(amount[j]>=e) {
						    	         amount[j]-=e; 	
						    		  System.out.println("Withdraw Successfull!");
					    		  } 
						         }
						         }
						 break;
				    case 4:	
						  System.out.println("Enter Account Number:");
						  c=sc.nextLong();
						  for(int j=0;j<100;j++) {
						    	  if(c==acc[j]) {
						    		  System.out.println("Account number:"+acc[j]+"name:"+name[j]+" balance:"+amount[j]);
						    	  }
						         }
						  break;
					case 5:
								for(int j=0;j<100;j++)
								{
									if(acc[j]!=0)
									System.out.println("Account number:"+acc[j]+" name:"+name[j]+" balance:"+amount[j]);
								}
								break;
					case 6:
						      break;
					default:
							System.out.println("enter valid option ");
							}
							}
							while(a!=6);
						
							}
					}
					
