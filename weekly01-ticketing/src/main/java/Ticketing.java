/*
내가 계획한 프로그램을 위해 필요한 것은 무엇인가
1. 처음에 어떻게 돌아가는 프로그램인지 알려줄 안내가 필요하다.
 -> 파일명과 pulic class 이름은 같아야한다. main메서드가 필요하다.
2. 상속 관계에서의 부모클래스가 필요하다. ->class Ticket
 -1. 공통으로 들어가는 필드와 메서드가 필요하다.
3. 상속 관계에서의 자식클래스가 필요하다.  -> class VipTicket, class WheelchairTicket, class LimitedTicket
 -1. 각각의 자식클래스만 가지고 있는 필드와 메서드가 필요하다. -> 오버라이딩? 아닌거같다~
 -2. 부모클래스의 필드와 메서드도 필요하다면 사용해야 한다. -> super였던거같은디~
4. 결과값을 알려주는 부분이 필요하다. -> 이것 역시 main메서드에 들어가야 할 것 같다.
5. 사용자의 입력을 받는 부분을 만들어야한다! ->으아아 입력 받을 매개변수도 정해야하는구나
 */

import java.util.Scanner;

public class Ticketing {
    public static  void main(String[] args) {
        int basePrice = 100000;

        System.out.println("╒◖═══════════════════════◗╕");
        System.out.println("안녕하세요, 사용자님! 티켓팅을 도와드리겠습니다!");
        System.out.println("═══════════════════════════");
        System.out.println("원하시는 티켓은 무엇인가요? \n 1.VIP석 2.휠체어석 3.시야제한석");
        Scanner sc = new Scanner(System.in);
        int seat = sc.nextInt(); //사용자의 입력을 받기 위해서 필요하다.
        if (seat ==1){
            System.out.println("좌석번호를 입력하세요(1~30)");
            int VipS = sc.nextInt();

            System.out.println("팬클럽 회원인가요? 1.예 2. 아니요");
            int VipF = sc.nextInt();

            VipTicket vipTicket = new VipTicket(VipS, basePrice, VipF);

            System.out.println("═══════════════════════════");
            System.out.println("사용자님의 예매내역");
            vipTicket.printInfo(); //
            System.out.println("╘◖═══════════════════════◗╛");

        } else if (seat == 2) {
            System.out.println("좌석번호를 입력하세요.(31~35)");
            int WhellS = sc.nextInt();
            System.out.println("동반자가 있으신가요?(연석으로 예매됩니다.) 1.예 2.아니요");
            int WhellF = sc.nextInt();

            WheechairTicket whellchairTicker = new WheechairTicket(WhellS, basePrice, WhellF);
            System.out.println("═══════════════════════════");
            System.out.println("사용자님의 예매내역");
            whellchairTicker.printInfo(); //
            System.out.println("╘◖═══════════════════════◗╛");

        } else {
            System.out.println("좌석번호를 입력하세요(37~40)");
            System.out.println("좌석별 차등 할인률이 적용됩니다!");
            int LimitS = sc.nextInt();


            LimitTicket limitTicket = new LimitTicket(LimitS, basePrice);

            System.out.println("═══════════════════════════");
            System.out.println("사용자님의 예매내역");
            limitTicket.printInfo(); //
            System.out.println("╘◖═══════════════════════◗╛");
        }




    }
}

class Ticket {
    int seatNo;
    int basePrice;

    Ticket(int seatNo, int basePrice) {
        this.seatNo = seatNo;
        this.basePrice = basePrice;
    }

    public int getPrice(){
        return basePrice;
    }

    public void printInfo(){
        System.out.println("좌석번호 : " + seatNo);
        System.out.println("최종가격 : " + getPrice() + "원");
    }
}

class VipTicket extends Ticket {
    private int fanClub; //private는 같은 클래스 안에만 가능

    public VipTicket(int seatNo, int basePrice, int fanClub) {
        super(seatNo, basePrice);
        this.fanClub = fanClub;
    }

    @Override
    public int getPrice() {
        int price = basePrice + 50000;

        if (fanClub == 1 ) {
            price = price - 10000;
        }
        return price;

    }
}

class WheechairTicket extends Ticket {
    private int Togeter;

    public WheechairTicket(int seatNo, int basePrice, int Togeter) {
        super(seatNo, basePrice);
        this.Togeter = Togeter;
    }
    @Override
    public int getPrice() {
        int price = basePrice / 2;
        if (Togeter == 1) {
            price = price + basePrice;
        }
        return price;
    }
    @Override
    public void printInfo() {
        super.printInfo();

        if (Togeter == 1) {
            System.out.println("동반자 좌석 : " + (seatNo+1));
        }
    }
}

class LimitTicket extends Ticket {
    private int limit;
    public LimitTicket(int seatNo, int basePrice) {
        super(seatNo, basePrice);
        this.limit = seatNo -36;
    }
    @Override
    public int getPrice() {
        int price = basePrice - 20000;
        if (limit == 1) {
            price -= 1000;
        } else if (limit == 2) {
            price -= 2000;

        } else if (limit == 3) {
            price -= 3000;
        } else {
            price -= 4000;
        }
        return price;
    }
}


