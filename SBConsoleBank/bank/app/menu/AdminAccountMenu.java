package bank.app.menu;

import bank.account.AccountService;
import bank.app.console.ConsoleMenu;
import bank.member.MemberService;

public class AdminAccountMenu extends ConsoleMenu {

	protected AdminAccountMenu(AccountService as, MemberService ms) {
		super(as, ms);
		this.menuList = new String[] {"돌아가기", "전체 계좌 목록", "회원별 계좌 목록"};
	}

	@Override
	public void run() {
		System.out.println("::: 계좌 관리 메뉴 :::");
		while (true) {
			int menu = selectMenu();
			switch (menu) {
			case 1 -> showAllAccounts();
			case 2 -> showMemberAccounts();
			case 0 -> {return;}
			case -1 -> System.out.println("숫자를 입력해주세요");
			default -> System.out.println("!! 메뉴에 있는 번호 선택 !!");
			}
		}
		
	}

	private void showAllAccounts() {
		System.out.println("::: 전체 계좌 목록 :::");
	}

	private void showMemberAccounts() {
		System.out.println("::: 회원별 계좌 목록 :::");
	}

}
