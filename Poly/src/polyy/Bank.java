package polyy;

public class Bank {
	private String bankName;
	private int bankCode;
	
	
	
	public Bank(String bankName, int bankCode) {
		
		this.bankName = bankName;
		this.bankCode = bankCode;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public int getBankCode() {
		return bankCode;
	}
	public void setBankCode(int bankCode) {
		this.bankCode = bankCode;
	}
	
	
	
	

}
