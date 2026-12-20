package com.burnpixel.game;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state){super.onCreate(state);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512|4096);setContentView(new Game(this));}
 static final int BG=0xff06100e, PANEL=0xff101d1a, EDGE=0xff536963, GOLD=0xffffc928, ORANGE=0xffff791b, WHITE=0xfff2f1e8, CYAN=0xff35d8f2;
 static class Pixel {float x,y;int kind;Pixel(float x,float y,int k){this.x=x;this.y=y;kind=k;}}
 static class Game extends View {
  Paint p=new Paint(3); Random random=new Random(); ArrayList<Pixel> pixels=new ArrayList<>(); SharedPreferences prefs;
  final int[] pixelColors={0xff71827c,0xffffbd29,0xffdce8f5,0xff27caff,0xffed55ed};
  final int[] values={1,8,15,25,50}; final String[] rarity={"COMMON","GOLD","PLATINUM","DIAMOND","RAINBOW"};
  long coins,gems,totalBurned; int power,range,width,world,worldProgress,rebirths,pet,charm,skin,abilityLevel;
  boolean[] pets=new boolean[5],charms=new boolean[5],skins=new boolean[8];
  float x,y,aimX,aimY,joyX,joyY,joyStartX,joyStartY; boolean firing,menu,dragging; String tab="UPGRADES";
  int bossHp,bossMax; long abilityReadyAt,abilityEndsAt,nextBossAt=350; long lastSave,lastTick,lastBossSpawn; int questBurn,questBoss,questAbility;
  String status="BURN PIXELS TO EARN COINS"; long statusUntil;
  final String[] petNames={"SPARK MITE","EMBER FOX","COIN DRONE","PRISM WYRM","TITAN CUB"};
  final int[] petCosts={0,2500,12000,60000,180000};
  final String[] charmNames={"LUCKY CHIP","WIDE EMBER","MAGNET CORE","BOSS SIGIL","GEM FINDER"};
  final int[] charmCosts={1000,3500,7000,18000,50000};
  final String[] skinNames={"CLASSIC FLAME","SOLAR BURST","FROST BURN","VOIDFIRE","NEON RAINBOW","GOLDEN TORCH","GALAXY CORE","TITAN'S WRATH"};
  final int[] skinCosts={0,500,1500,4000,9000,18000,40000,90000};
  Game(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);prefs=c.getSharedPreferences("burn_save",0);load();for(int i=0;i<230;i++)spawn();lastTick=System.currentTimeMillis();}
  void load(){coins=prefs.getLong("coins",0);gems=prefs.getLong("gems",0);totalBurned=prefs.getLong("total",0);power=prefs.getInt("power",1);range=prefs.getInt("range",1);width=prefs.getInt("width",1);world=prefs.getInt("world",1);worldProgress=prefs.getInt("progress",0);rebirths=prefs.getInt("rebirths",0);pet=prefs.getInt("pet",0);charm=prefs.getInt("charm",0);skin=prefs.getInt("skin",0);abilityLevel=prefs.getInt("ability",1);for(int i=0;i<pets.length;i++)pets[i]=prefs.getBoolean("pet"+i,i==0);for(int i=0;i<charms.length;i++)charms[i]=prefs.getBoolean("charm"+i,false);for(int i=0;i<skins.length;i++)skins[i]=prefs.getBoolean("skin"+i,i==0);pets[0]=true;charms[0]=true;skins[0]=true;nextBossAt=prefs.getLong("nextBoss",350);}
  void save(){SharedPreferences.Editor e=prefs.edit().putLong("coins",coins).putLong("gems",gems).putLong("total",totalBurned).putInt("power",power).putInt("range",range).putInt("width",width).putInt("world",world).putInt("progress",worldProgress).putInt("rebirths",rebirths).putInt("pet",pet).putInt("charm",charm).putInt("skin",skin).putInt("ability",abilityLevel).putLong("nextBoss",nextBossAt);for(int i=0;i<pets.length;i++)e.putBoolean("pet"+i,pets[i]);for(int i=0;i<charms.length;i++)e.putBoolean("charm"+i,charms[i]);for(int i=0;i<skins.length;i++)e.putBoolean("skin"+i,skins[i]);e.apply();lastSave=System.currentTimeMillis();}
  void spawn(){int n=random.nextInt(100);int k=n<1?4:n<5?3:n<12?2:n<25?1:0;pixels.add(new Pixel(.03f+random.nextFloat()*.94f,.12f+random.nextFloat()*.72f,k));}
  void box(Canvas c,float l,float t,float r,float b,int color,float rad){p.setStyle(Paint.Style.FILL);p.setColor(color);c.drawRoundRect(l,t,r,b,rad,rad,p);}
  void stroke(Canvas c,float l,float t,float r,float b,int color,float rad,float sw){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(sw);p.setColor(color);c.drawRoundRect(l,t,r,b,rad,rad,p);p.setStyle(Paint.Style.FILL);}
  void text(Canvas c,String s,float a,float b,float size,int color){p.setStyle(Paint.Style.FILL);p.setColor(color);p.setTextSize(size);p.setTypeface(Typeface.create("monospace",Typeface.BOLD));c.drawText(s,a,b,p);}
  float scale(){return Math.max(.72f,Math.min(1.35f,getWidth()/1100f));}
  @Override protected void onDraw(Canvas c){super.onDraw(c);float w=getWidth(),h=getHeight(),s=scale();if(x==0){x=w*.5f;y=h*.55f;aimX=x+150;aimY=y-20;}c.drawColor(BG);
   p.setColor(0xff10201c);for(int i=0;i<110;i++){float gx=(i*173)%Math.max(1,(int)w),gy=(i*97)%Math.max(1,(int)h);c.drawRect(gx,gy,gx+2,gy+2,p);}
   for(Pixel d:pixels){float xx=d.x*w,yy=d.y*h;box(c,xx-5*s,yy-5*s,xx+5*s,yy+5*s,pixelColors[d.kind],2*s);if(d.kind>=3){p.setColor(0x667eeeff);c.drawCircle(xx,yy,9*s,p);}}
   if(firing){float dx=aimX-x,dy=aimY-y,dist=(float)Math.hypot(dx,dy);float ex=x+dx/Math.max(1,dist)*Math.min(dist,180+range*42)*s,ey=y+dy/Math.max(1,dist)*Math.min(dist,180+range*42)*s;p.setStrokeCap(Paint.Cap.ROUND);p.setColor(0x66ff6417);p.setStrokeWidth((27+width*7)*s);c.drawLine(x,y,ex,ey,p);p.setColor(ORANGE);p.setStrokeWidth((12+width*3)*s);c.drawLine(x,y,ex,ey,p);p.setColor(0xfffff4cf);p.setStrokeWidth(4*s);c.drawLine(x,y,ex,ey,p);}
   box(c,x-12*s,y-12*s,x+12*s,y+12*s,skinColor(),5*s);box(c,x-5*s,y-16*s,x+5*s,y-9*s,0xffffd24a,3*s);
   drawHud(c,w,s);drawControls(c,w,h,s);if(menu)drawMenu(c,w,h,s);
   long now=System.currentTimeMillis();if(firing&&!menu&&now-lastTick>=42){burn();lastTick=now;}if(abilityEndsAt>0&&now>abilityEndsAt){abilityEndsAt=0;status("OVERDRIVE ENDED");}if(now-lastSave>8000)save();postInvalidateDelayed(33);
  }
  int skinColor(){int[] cs={0xffe85a91,0xffff9b24,0xff62d9ff,0xff9d54ef,0xff45f0cf,0xffffd348,0xffbd80ff,0xffff5548};return cs[skin%cs.length];}
  void drawHud(Canvas c,float w,float s){box(c,18*s,12*s,340*s,77*s,PANEL,12*s);stroke(c,18*s,12*s,340*s,77*s,EDGE,12*s,2*s);text(c,"WORLD "+world+"  /  "+worldName(),31*s,33*s,12*s,0xffa9c2b9);box(c,31*s,43*s,324*s,55*s,0xff263a34,6*s);box(c,33*s,45*s,33*s+289*s*Math.min(1,worldProgress/(float)worldGoal()),53*s,ORANGE,5*s);text(c,worldProgress+" / "+worldGoal()+" PIXELS",31*s,69*s,10*s,WHITE);
   box(c,w-260*s,12*s,w-18*s,55*s,0xff332513,12*s);text(c,"🟡 "+fmt(coins)+"   ◆ "+fmt(gems),w-245*s,38*s,15*s,GOLD);
   if(bossHp>0){box(c,w*.37f,72*s,w*.63f,91*s,0xff492323,8*s);box(c,w*.37f,72*s,w*(.37f+.26f*bossHp/(float)bossMax),91*s,0xffff4938,8*s);text(c,"PIXEL TITAN  "+bossHp+"/"+bossMax,w*.425f,68*s,11*s,WHITE);}
   text(c,"POWER "+power+"   RANGE "+range+"   WIDTH "+width+"   REBIRTH "+rebirths, w*.34f,25*s,10*s,0xff9fc1b7);
  }
  String worldName(){String[] a={"THE BEGINNING","MOLTEN FIELDS","FROST CIRCUIT","CRYSTAL ABYSS","RAINBOW FRONTIER","VOID CORE"};return a[Math.min(a.length-1,world-1)];}
  int worldGoal(){return 220+world*130;}
  String fmt(long v){if(v>=1000000)return String.format(java.util.Locale.US,"%.1fM",v/1000000f);if(v>=1000)return String.format(java.util.Locale.US,"%.1fK",v/1000f);return ""+v;}
  void drawControls(Canvas c,float w,float h,float s){float base=h-75*s;p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(4*s);p.setColor(EDGE);c.drawCircle(100*s,base,58*s,p);c.drawCircle(w-100*s,base,58*s,p);p.setStyle(Paint.Style.FILL);p.setColor(0xffdfe5e1);c.drawCircle(joyX==0?100*s:joyX,joyY==0?base:joyY,22*s,p);box(c,w-145*s,base-34*s,w-55*s,base+34*s,ORANGE,30*s);text(c,"FIRE",w-122*s,base+5*s,12*s,0xff201207);
   String[] a={"UPGRADES","PETS","CHARMS","CHESTS","ABILITIES"};float bw=w/5;for(int i=0;i<a.length;i++){float l=i*bw+5*s;box(c,l,h-39*s,l+bw-10*s,h-6*s,0xff172a26,7*s);text(c,a[i],l+8*s,h-18*s,Math.max(8,10*s),WHITE);}
   text(c,"BURN "+totalBurned+"   QUEST: "+questBurn+"/100",w*.36f,h-53*s,10*s,0xffb7c9c0);if(!status.isEmpty()&&System.currentTimeMillis()<statusUntil)text(c,status,w*.38f, h*.18f,13*s,GOLD);
  }
  void status(String a){status=a;statusUntil=System.currentTimeMillis()+2300;}
  void burn(){float dx=aimX-x,dy=aimY-y,dist=(float)Math.hypot(dx,dy);if(dist<1)return;float nx=dx/dist,ny=dy/dist;float max=180+range*42,wide=12+width*8;Iterator<Pixel> it=pixels.iterator();int hit=0;while(it.hasNext()){Pixel d=it.next();float rx=d.x*getWidth()-x,ry=d.y*getHeight()-y,along=rx*nx+ry*ny,side=Math.abs(rx*ny-ry*nx);if(along>0&&along<max&&side<wide){double mult=1+rebirths*.12;if(pet==1)mult*=1.2;if(pet==2)mult*=1.35;if(pet==3)mult*=1.65;if(pet==4)mult*=1.5;if(charm==0){}if(charm==1&&d.kind>0)mult*=1.3;if(charm==4)mult*=1.2;if(abilityEndsAt>System.currentTimeMillis())mult*=2;long reward=(long)(values[d.kind]*power*world*mult);coins+=reward;if(d.kind>=3&&random.nextInt(4)==0)gems++;totalBurned++;worldProgress++;questBurn++;hit++;it.remove();spawn();}}
   if(bossHp>0&&hit>0){bossHp-=hit*power;if(bossHp<=0){bossHp=0;long prize=world*2500L+power*150L;coins+=prize;gems+=2+world;questBoss++;status("TITAN DEFEATED! +"+fmt(prize)+" COINS");}}
   if(bossHp==0&&totalBurned>=nextBossAt){startBoss();nextBossAt+=350;}if(worldProgress>=worldGoal()){world++;worldProgress=0;coins+=world*1000L;gems++;status("WORLD UNLOCKED: "+worldName());}if(questBurn>=100){questBurn=0;coins+=1000;gems++;status("QUEST COMPLETE! +1 GEM");}if(hit>0&&totalBurned%25==0)save();
  }
  void startBoss(){bossMax=80+world*35+rebirths*20;bossHp=bossMax;status("PIXEL TITAN HAS APPEARED!");}
  long upgradeCost(int i){int lv=i==0?power:i==1?range:width;return (long)(i==0?160:i==1?130:190)*lv*lv*world;}
  void buyUpgrade(int i){long cost=upgradeCost(i);if(coins<cost){status("NOT ENOUGH COINS");return;}coins-=cost;if(i==0)power++;if(i==1)range++;if(i==2)width++;status("UPGRADE PURCHASED");}
  void openChest(int tier){long[] cost={600,3500,16000};if(coins<cost[tier]){status("NOT ENOUGH COINS");return;}coins-=cost[tier];int roll=random.nextInt(100);int got=roll<2+tier*2?7:roll<9+tier*7?6:roll<30+tier*8?5:roll<60?4:1+random.nextInt(4);if(!skins[got]){skins[got]=true;skin=got;status("NEW SKIN: "+skinNames[got]);}else{coins+=cost[tier]/3;status("DUPLICATE SKIN - PARTIAL REFUND");}save();}
  void rebirth(){long need=250000L*world;if(coins<need){status("NEED "+fmt(need)+" COINS TO REBIRTH");return;}coins=0;power=1;range=1;width=1;world=1;worldProgress=0;rebirths++;gems+=5+rebirths*2;status("REBIRTH! PERMANENT BONUS INCREASED");save();}
  void buyPet(int i){if(pets[i]){pet=i;status("PET EQUIPPED");return;}if(coins>=petCosts[i]){coins-=petCosts[i];pets[i]=true;pet=i;status("NEW PET UNLOCKED!");}else status("NOT ENOUGH COINS");}
  void buyCharm(int i){if(charms[i]){charm=i;status("CHARM EQUIPPED");return;}if(coins>=charmCosts[i]){coins-=charmCosts[i];charms[i]=true;charm=i;status("NEW CHARM UNLOCKED!");}else status("NOT ENOUGH COINS");}
  void buySkin(int i){if(skins[i]){skin=i;status("SKIN EQUIPPED");return;}if(coins>=skinCosts[i]){coins-=skinCosts[i];skins[i]=true;skin=i;status("NEW SKIN UNLOCKED!");}else status("NOT ENOUGH COINS");}
  void useAbility(int i){if(System.currentTimeMillis()<abilityReadyAt){status("ABILITY RECHARGING");return;}if(i==0){abilityEndsAt=System.currentTimeMillis()+5000;status("OVERDRIVE! DOUBLE COINS");}else if(i==1){for(int j=0;j<18;j++){Pixel d=pixels.get(random.nextInt(pixels.size()));coins+=values[d.kind]*power*world*3L;totalBurned++;pixels.remove(d);spawn();}status("NOVA BLAST!");}else{if(bossHp>0){bossHp-=bossMax/2;status("TITAN STRIKE!");if(bossHp<=0){bossHp=0;coins+=world*2500L;gems+=world;}}else{coins+=world*300L;status("COIN SURGE!");}}abilityReadyAt=System.currentTimeMillis()+20000;}
  void drawMenu(Canvas c,float w,float h,float s){float l=18*s,t=74*s,r=w-18*s,b=h-52*s;box(c,l,t,r,b,0xf008120f,15*s);stroke(c,l,t,r,b,EDGE,15*s,3*s);text(c,tab+"  /  PROGRESSION",l+22*s,t+31*s,17*s,GOLD);text(c,"COINS "+fmt(coins)+"  ◆ "+gems,w-260*s,t+31*s,12*s,WHITE);String[] rows;
   if(tab.equals("UPGRADES"))rows=new String[]{"FLAME POWER  LV "+power+"   COST "+fmt(upgradeCost(0)),"FLAME RANGE  LV "+range+"   COST "+fmt(upgradeCost(1)),"FLAME WIDTH  LV "+width+"   COST "+fmt(upgradeCost(2)),"REBIRTH  RESET UPGRADES  /  "+fmt(250000L*world)+" COINS"};
   else if(tab.equals("PETS"))rows=new String[5];else if(tab.equals("CHARMS"))rows=new String[5];else if(tab.equals("CHESTS"))rows=new String[]{"EMBER CHEST  /  600 COINS","MOLTEN CHEST  /  3,500 COINS","PRISM CHEST  /  16,000 COINS","SKINS OWNED: "+owned(skins)+" / 8"};
   else rows=new String[]{"OVERDRIVE  /  5 SEC DOUBLE COINS","NOVA BLAST  /  BURN 18 PIXELS","TITAN STRIKE  /  HEAVY BOSS DAMAGE","COOLDOWN: "+Math.max(0,(abilityReadyAt-System.currentTimeMillis())/1000)+" SEC","PIXEL TITAN  /  "+(bossHp>0?"ACTIVE":"WAITING")};
   for(int i=0;i<rows.length;i++){float yy=t+52*s+i*48*s;if(tab.equals("PETS"))rows[i]=petNames[i]+"  /  "+(pets[i]?"OWNED - "+(pet==i?"EQUIPPED":"TAP TO EQUIP"):fmt(petCosts[i])+" COINS");if(tab.equals("CHARMS"))rows[i]=charmNames[i]+"  /  "+(charms[i]?"OWNED - "+(charm==i?"EQUIPPED":"TAP TO EQUIP"):fmt(charmCosts[i])+" COINS");box(c,l+16*s,yy,r-16*s,yy+38*s,0xff192b27,7*s);text(c,rows[i],l+30*s,yy+25*s,Math.max(9,12*s),i==3&&tab.equals("UPGRADES")?0xffff9b65:WHITE);}
   text(c,"EQUIPPED: "+petNames[pet]+"  /  "+charmNames[charm]+"  /  "+skinNames[skin],l+25*s,b-14*s,10*s,0xff9fc1b7);text(c,"TAP OUTSIDE OR TOP RIGHT TO CLOSE",r-290*s,t+31*s,9*s,0xff92aaa1);
  }
  int owned(boolean[] a){int n=0;for(boolean b:a)if(b)n++;return n;}
  public boolean onTouchEvent(MotionEvent e){float tx=e.getX(),ty=e.getY(),w=getWidth(),h=getHeight(),s=scale(),base=h-75*s;if(e.getAction()==MotionEvent.ACTION_DOWN){if(menu){float l=18*s,t=74*s,r=w-18*s,b=h-52*s;if(tx<l||tx>r||ty<t||ty>b||ty<t+43*s){menu=false;invalidate();return true;}int i=(int)((ty-(t+52*s))/(48*s));if(tab.equals("UPGRADES")){if(i<3)buyUpgrade(i);else if(i==3)rebirth();}else if(tab.equals("PETS")&&i>=0&&i<5)buyPet(i);else if(tab.equals("CHARMS")&&i>=0&&i<5)buyCharm(i);else if(tab.equals("CHESTS")&&i>=0&&i<3)openChest(i);else if(tab.equals("ABILITIES")&&i>=0&&i<3)useAbility(i);save();invalidate();return true;}
    if(ty>h-43*s){String[] a={"UPGRADES","PETS","CHARMS","CHESTS","ABILITIES"};tab=a[Math.max(0,Math.min(4,(int)(tx/(w/5))))];menu=true;invalidate();return true;}
    if(tx>w-165*s&&ty>base-55*s){firing=true;aimX=tx;aimY=ty;return true;}
    if(tx<180*s&&ty>base-120*s){dragging=true;joyStartX=tx;joyStartY=ty;joyX=tx;joyY=ty;movePlayer(tx,ty);return true;}
    aimX=tx;aimY=ty;return true;
   }if(e.getAction()==MotionEvent.ACTION_MOVE){if(menu)return true;if(dragging){joyX=tx;joyY=ty;movePlayer(tx,ty);}else if(firing){aimX=tx;aimY=ty;}else{aimX=tx;aimY=ty;}invalidate();return true;}
   if(e.getAction()==MotionEvent.ACTION_UP||e.getAction()==MotionEvent.ACTION_CANCEL){firing=false;dragging=false;joyX=joyY=0;save();invalidate();return true;}return true;}
  void movePlayer(float tx,float ty){float w=getWidth(),h=getHeight();x=Math.max(25,Math.min(w-25,x+(tx-joyStartX)*.35f));y=Math.max(100,Math.min(h-125,y+(ty-joyStartY)*.35f));joyStartX=tx;joyStartY=ty;}
 }
}
