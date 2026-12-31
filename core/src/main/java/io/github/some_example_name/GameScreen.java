package io.github.some_example_name;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import javax.lang.model.type.ArrayType;
import java.util.ArrayList;
import java.util.Random;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import java.util.WeakHashMap;

public class GameScreen {
    private ArrayList <Player> userTeam = new ArrayList<Player>();
    private ArrayList <Player> opp = new ArrayList<Player>();
    private ArrayList <Integer> tempList = new ArrayList<Integer>();
    private Teams teams = new Teams();
    private ShapeRenderer sr = new ShapeRenderer();
    private Random rand = new Random();
    private boolean init = true, kickoff = true, go = true, inFormation = false, tackled = false, forwardPass = false, ruckOccur = false;
    private int inRuckCount = 0, x = 500, y = 520, temp = 0, kickPlayer, whereKick, tempPlayer, noOneInRuck = 0, count = 0, teamwithball = -1, playerDistance, playerWithBall, formationCount, crashCount=0, pass, oppRuck = 0;
    private int maxCrash = Main.crashBalls;
    private BitmapFont font = new BitmapFont();
    private SpriteBatch batch = new SpriteBatch();
    //testing
    Player p1 = new Player(5,5,5,5,"1",500,300,"1",true,1);
    Player p2 = new Player(5,5,5,5,"1",530,320,"1",true,1);
    public void gameScreen (){
        //fill teams with players
        if (init){
            //userTeam = Main.starting;
            teams.easyInit(userTeam);
            teams.easyInit(opp);
            /*
            for (int i = 0; i<15;i++){
                team2.get(i).setX(team2.get(i).getX()+50);
                team2.get(i).setY(team2.get(i).getY());
            }*/
            init=false;
        }

        // create the pitch for the players
        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.setColor(Color.OLIVE);
        sr.rect(0,0,1200,600);
        //side lines
        sr.setColor(Color.WHITE);
        //right side
        sr.rect(50,20,1100,5);
        //Left side
        sr.rect(50,575,1100,5);
        //back left
        sr.rect(50,20,5,555);
        //back right
        sr.rect(1145,20,5,555);
        //tri line R
        sr.rect(1045,20,5,555);
        //tri line L
        sr.rect(150,20,5,555);
        //halfway
        sr.rect(592,20,5,555);
        //lineout lines
        sr.rect(200,40,30,5);
        sr.rect(400,40,30,5);
        sr.rect(753,40,30,5);
        sr.rect(965,40,30,5);

        sr.rect(200,90,30,5);
        sr.rect(400,90,30,5);
        sr.rect(753,90,30,5);
        sr.rect(965,90,30,5);

        sr.rect(212, 40,5,50);
        sr.rect(412, 40,5,50);
        sr.rect(765, 40,5,50);
        sr.rect(977, 40,5,50);


        sr.rect(200,555,30,5);
        sr.rect(400,555,30,5);
        sr.rect(753,555,30,5);
        sr.rect(965,555,30,5);

        sr.rect(200,505,30,5);
        sr.rect(400,505,30,5);
        sr.rect(753,505,30,5);
        sr.rect(965,505,30,5);

        sr.rect(212, 505,5,50);
        sr.rect(412, 505,5,50);
        sr.rect(765, 505,5,50);
        sr.rect(977, 505,5,50);
        sr.end();
        /*for(int i = 0; i<15; i++){
            team1.get(i).draw(sr);
            team2.get(i).draw(sr);
        }
        team1.get(7).setHasBall(true);
        attackFormation(team1, 0);
        defensiveFormation(team1,team2, 1);*/

        // simulation of the game
        //setup kickoff
        if (kickoff){
            count = 0;
            x = 500;
            y = 520;
            for (int i = 0; i<3;i++){
                userTeam.get(i).setX(x);
                userTeam.get(i).setY(y);
                y-=240;
            }
            x-=200;
            y=520;
            for (int i=3; i<7; i++){
                userTeam.get(i).setX(x);
                userTeam.get(i).setY(y);
                y-=155;
            }
            x-=130;
            y=280;
            userTeam.get(7).setX(x);
            userTeam.get(7).setY(y);
            y=450;
            x=400;
            for (int i=8; i<11; i++){
                userTeam.get(i).setX(x);
                userTeam.get(i).setY(y);
                y-=155;
            }
            x=225;
            y=470;
            for (int i=11; i<15; i++){
                userTeam.get(i).setX(x);
                userTeam.get(i).setY(y);
                y-=130;
            }

            // find the best kicker in opp
            for (int i = 0; i<opp.size(); i++){
                if (opp.get(i).getKicking() > temp){
                    temp = opp.get(i).getKicking();
                    kickPlayer = i;
                }
            }
            opp.get(kickPlayer).setHasBall(true);
            opp.get(7).setY(opp.get(kickPlayer).getY());
            opp.get(7).setX(opp.get(kickPlayer).getX());
            opp.get(kickPlayer).setY(300);
            opp.get(kickPlayer).setX(620);

            //start game
            whereKick = rand.nextInt(1,15);
            for (int i=0; i<15; i++){
                if (i == whereKick){
                    x = userTeam.get(i).getX();
                    y = userTeam.get(i).getY();
                    whereKick=i;
                    break;
                }
            }
            kickoff=false;
        }
        //wait 2 secs before game start
        if (go) {
            if (count > 60) {
                opp.get(kickPlayer).setHasBall(false);
                userTeam.get(whereKick).setHasBall(true);
                go=false;
            }
        }

        if(count>60){
            //step 1 = determine which team has the ball
            for (int i = 0; i<userTeam.size(); i++){
                if (userTeam.get(i).isHasBall()){
                    teamwithball = 0;
                    break;
                }
                if (opp.get(i).isHasBall()){
                    teamwithball = 1;
                    break;
                }
            }

            //make teams do right move
            if (teamwithball == 0){
                // find who has ball
                for (int i = 0; i<15; i++){
                    if (userTeam.get(i).isHasBall()){
                        playerWithBall = i;
                        break;
                    }
                }

                if (!inFormation) {
                    if (!inFormation) {

                        // Only allow tackles when there is no active ruck
                        if (!ruckOccur) {
                            for (int i = 0; i < opp.size(); i++) {
                                if (tackled(userTeam.get(playerWithBall), opp.get(i))) {
                                    opp.get(i).setTackled(true);
                                    tackled = true;
                                    crashCount++;
                                }
                            }
                        }
                    }
                    if (tackled) {
                        ruckOccur = true;
                        for (int i = 0; i < userTeam.size(); i++) {
                            if (inRuckCount < 2) {
                                if (ruck(userTeam.get(i), userTeam.get(playerWithBall))) {
                                    if (i == userTeam.get(playerWithBall).getId()) {
                                    } else {
                                        noOneInRuck++;
                                        if (userTeam.get(i).getX() < userTeam.get(playerWithBall).getX() - 10) {
                                            userTeam.get(i).setX(userTeam.get(i).getX() + userTeam.get(i).getSpeed() / 2);
                                        }
                                        if (userTeam.get(i).getY() > userTeam.get(playerWithBall).getY()) {
                                            userTeam.get(i).setY(userTeam.get(i).getY() - userTeam.get(i).getSpeed() / 2);
                                        }
                                        if (userTeam.get(i).getY() < userTeam.get(playerWithBall).getY()) {
                                            userTeam.get(i).setY(userTeam.get(i).getY() + userTeam.get(i).getSpeed() / 2);
                                        }
                                        if ((userTeam.get(i).getY() <= userTeam.get(playerWithBall).getY() + 25 && userTeam.get(i).getY() + 20 >= userTeam.get(playerWithBall).getY() - 5)) {
                                            if (userTeam.get(i).getX() <= userTeam.get(playerWithBall).getX() + 25 && userTeam.get(i).getX() + 20 >= userTeam.get(playerWithBall).getX() - 5) {
                                                userTeam.get(i).setInRuck(true);
                                                inRuckCount++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // opposition can jackle
                        if (oppRuck < 2) {
                            for (int i = 0; i < opp.size(); i++) {
                                if (!opp.get(i).isTackled()) {
                                    if (ruck(opp.get(i), userTeam.get(playerWithBall))) {
                                        if (opp.get(i).getX() < userTeam.get(playerWithBall).getX() - 10) {
                                            opp.get(i).setX(opp.get(i).getX() + opp.get(i).getSpeed() / 2);
                                        }
                                        if (opp.get(i).getY() > userTeam.get(playerWithBall).getY()) {
                                            opp.get(i).setY(opp.get(i).getY() - opp.get(i).getSpeed() / 2);
                                        }
                                        if (opp.get(i).getY() < userTeam.get(playerWithBall).getY()) {
                                            opp.get(i).setY(opp.get(i).getY() + opp.get(i).getSpeed() / 2);
                                        }
                                        if ((opp.get(i).getY() <= userTeam.get(playerWithBall).getY() + 25 && opp.get(i).getY() + 20 >= userTeam.get(playerWithBall).getY() - 5)) {
                                            if (opp.get(i).getX() <= userTeam.get(playerWithBall).getX() + 25 && opp.get(i).getX() + 20 >= userTeam.get(playerWithBall).getX() - 5) {
                                                opp.get(i).setInRuck(true);
                                                oppRuck++;
                                                if (inRuckCount < 2) {

                                                    // Change possession to opposition
                                                    for (int j = 0; j < userTeam.size(); j++) {
                                                        userTeam.get(j).setHasBall(false);
                                                        userTeam.get(j).setInRuck(false);
                                                        userTeam.get(j).setTackled(false);

                                                        opp.get(j).setHasBall(false);
                                                        opp.get(j).setInRuck(false);
                                                        opp.get(j).setTackled(false);
                                                    }

                                                    opp.get(i).setHasBall(true);

                                                    // Reset ruck variables
                                                    inRuckCount = 0;
                                                    oppRuck = 0;
                                                    noOneInRuck = 0;
                                                    crashCount = 0;
                                                    tackled = false;
                                                    inFormation = false;
                                                    forwardPass = false;
                                                    ruckOccur = false;

                                                    teamwithball = 1;
                                                    playerWithBall = i;

                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (teamwithball == 0) {
                            if (noOneInRuck == 0) {
                                playerDistance = 10000;
                                for (int i = 0; i < userTeam.size(); i++) {
                                    temp = userTeam.get(i).getY() - userTeam.get(playerWithBall).getY();
                                    if (temp == Math.abs(temp) && temp < playerDistance) {
                                        playerDistance = temp;
                                        tempPlayer = i;
                                    }
                                }
                                if (userTeam.get(tempPlayer).getX() < userTeam.get(playerWithBall).getX() - 10) {
                                    userTeam.get(tempPlayer).setX(userTeam.get(tempPlayer).getX() + userTeam.get(tempPlayer).getSpeed() / 2);
                                }
                                if (userTeam.get(tempPlayer).getY() > userTeam.get(playerWithBall).getY()) {
                                    userTeam.get(tempPlayer).setY(userTeam.get(tempPlayer).getY() - userTeam.get(tempPlayer).getSpeed() / 2);
                                }
                                if (userTeam.get(tempPlayer).getY() < userTeam.get(playerWithBall).getY()) {
                                    userTeam.get(tempPlayer).setY(userTeam.get(tempPlayer).getY() + userTeam.get(tempPlayer).getSpeed() / 2);
                                }
                                if ((userTeam.get(tempPlayer).getY() <= userTeam.get(playerWithBall).getY() + 25 && userTeam.get(tempPlayer).getY() + 20 >= userTeam.get(playerWithBall).getY() - 5)) {
                                    if (userTeam.get(tempPlayer).getX() <= userTeam.get(playerWithBall).getX() + 25 && userTeam.get(tempPlayer).getX() + 20 >= userTeam.get(playerWithBall).getX() - 5) {
                                        userTeam.get(tempPlayer).setInRuck(true);
                                        inRuckCount++;
                                    }
                                }
                            }
                            noOneInRuck = 0;

                            if (inRuckCount > 1) {
                                // pass to where it needs to go
                                //set who has ball from the ruck

                                for (int i = 0; i < userTeam.size(); i++) {
                                    if (i == playerWithBall) {
                                    } else if (userTeam.get(i).isInRuck()) {
                                        userTeam.get(playerWithBall).setHasBall(false);
                                        userTeam.get(i).setHasBall(true);
                                        playerWithBall = i;
                                        break;
                                    }
                                }
                                pass = pass(userTeam, opp);
                                if (crashCount >= maxCrash) {
                                    pass = rand.nextInt(1, 3);
                                    crashCount = 0;
                                }

                                switch (pass) {
                                    case 0:
                                        userTeam.get(playerWithBall).setX(userTeam.get(playerWithBall).getX() + userTeam.get(playerWithBall).getSpeed() / 2);
                                        break;
                                    case 1:
                                        playerDistance = 10000;
                                        temp = 0;
                                        // find player above player with ball
                                        for (int i = 0; i < userTeam.size(); i++) {
                                            temp = userTeam.get(i).getY() - userTeam.get(playerWithBall).getY();
                                            if (!userTeam.get(i).isTackled()) {
                                                if (!userTeam.get(i).isInRuck()) {
                                                    if (temp == Math.abs(temp) && temp < playerDistance) {
                                                        playerDistance = temp;
                                                        tempPlayer = i;

                                                    }
                                                }
                                            }
                                        }
                                        userTeam.get(playerWithBall).setHasBall(false);
                                        userTeam.get(tempPlayer).setHasBall(true);
                                        if (userTeam.get(tempPlayer).getX() > userTeam.get(playerWithBall).getX()) {
                                            forwardPass = true;
                                        }
                                        playerWithBall = tempPlayer;
                                        break;

                                    case 2:
                                        playerDistance = -10000;
                                        temp = 0;
                                        // find player below player with ball
                                        for (int i = 0; i < userTeam.size(); i++) {
                                            temp = userTeam.get(i).getY() - userTeam.get(playerWithBall).getY();
                                            if (!userTeam.get(i).isTackled()) {
                                                if (!userTeam.get(i).isInRuck()) {
                                                    if (temp != Math.abs(temp) && temp > playerDistance) {
                                                        playerDistance = temp;
                                                        tempPlayer = i;
                                                    }
                                                }
                                            }
                                        }
                                        userTeam.get(playerWithBall).setHasBall(false);
                                        userTeam.get(tempPlayer).setHasBall(true);
                                        if (userTeam.get(tempPlayer).getX() > userTeam.get(playerWithBall).getX()) {
                                            forwardPass = true;
                                        }
                                        playerWithBall = tempPlayer;
                                        break;
                                }


                                temp = 0;
                                for (int i = 0; i < userTeam.size(); i++) {
                                    if (userTeam.get(i).isInRuck()) {
                                        userTeam.get(i).setInRuck(false);
                                    }
                                    if (opp.get(i).isTackled()) {
                                        opp.get(i).setTackled(false);
                                    }
                                    if (userTeam.get(i).isHasBall()) {
                                        temp++;
                                    }
                                    if (temp == 1) {
                                        tackled = false;
                                    }
                                }
                                inRuckCount = 0;
                                ruckOccur = false;
                                forwardPass = false;
                                oppRuck = 0;
                            }
                        }
                    }
                    else{
                        userTeam.get(playerWithBall).setX(userTeam.get(playerWithBall).getX() + userTeam.get(playerWithBall).getSpeed()/2);
                        for (int i = 0; i < userTeam.size(); i++) {
                            tempList.add(userTeam.get(i).getX());
                        }

                        attackFormation(userTeam, 0);
                        defensiveFormation(userTeam, opp, 1);

                        for (int i = 0; i < userTeam.size(); i++) {
                            if (userTeam.get(i).getX() == tempList.get(i)) {
                                formationCount++;
                            }
                        }
                        // check if in formation
                        if (formationCount == 15) {
                            inFormation = true;
                        }
                        formationCount = 0;
                        tempList.clear();
                    }
                }
            }
            if (teamwithball == 1){
                // find who has ball
                for (int i = 0; i<15; i++){
                    if (opp.get(i).isHasBall()){
                        playerWithBall = i;
                        break;
                    }
                }

                if (!inFormation) {

                    // Only allow tackles when there is no active ruck
                    if (!ruckOccur) {
                        for (int i = 0; i < userTeam.size(); i++) {
                            if (tackled(opp.get(playerWithBall), userTeam.get(i))) {
                                userTeam.get(i).setTackled(true);
                                tackled = true;
                                crashCount++;
                            }
                        }
                    }
                    if (tackled) {
                        for (int i = 0; i < opp.size(); i++) {
                            if (inRuckCount < 2) {
                                if (ruck(opp.get(i), opp.get(playerWithBall))) {
                                    if (i == opp.get(playerWithBall).getId()) {
                                    } else {
                                        noOneInRuck++;
                                        if (opp.get(i).getX() < opp.get(playerWithBall).getX() - 10) {
                                            opp.get(i).setX(opp.get(i).getX() + opp.get(i).getSpeed() / 2);
                                        }
                                        if (opp.get(i).getY() > opp.get(playerWithBall).getY()) {
                                            opp.get(i).setY(opp.get(i).getY() - opp.get(i).getSpeed() / 2);
                                        }
                                        if (opp.get(i).getY() < opp.get(playerWithBall).getY()) {
                                            opp.get(i).setY(opp.get(i).getY() + opp.get(i).getSpeed() / 2);
                                        }
                                        if ((opp.get(i).getY() <= opp.get(playerWithBall).getY() + 25 && opp.get(i).getY() + 20 >= opp.get(playerWithBall).getY() - 5)) {
                                            if (opp.get(i).getX() <= opp.get(playerWithBall).getX() + 25 && opp.get(i).getX() + 20 >= opp.get(playerWithBall).getX() - 5) {
                                                opp.get(i).setInRuck(true);
                                                inRuckCount++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // opposition can jackle
                        if (oppRuck < 2) {
                            for (int i = 0; i < userTeam.size(); i++) {
                                if (!userTeam.get(i).isTackled()) {
                                    if (ruck(userTeam.get(i), opp.get(playerWithBall))) {
                                        if (userTeam.get(i).getX() < opp.get(playerWithBall).getX() - 10) {
                                            userTeam.get(i).setX(userTeam.get(i).getX() + userTeam.get(i).getSpeed() / 2);
                                        }
                                        if (userTeam.get(i).getY() > opp.get(playerWithBall).getY()) {
                                            userTeam.get(i).setY(userTeam.get(i).getY() - userTeam.get(i).getSpeed() / 2);
                                        }
                                        if (userTeam.get(i).getY() < opp.get(playerWithBall).getY()) {
                                            userTeam.get(i).setY(userTeam.get(i).getY() + userTeam.get(i).getSpeed() / 2);
                                        }
                                        if ((userTeam.get(i).getY() <= opp.get(playerWithBall).getY() + 25 && userTeam.get(i).getY() + 20 >= opp.get(playerWithBall).getY() - 5)) {
                                            if (userTeam.get(i).getX() <= opp.get(playerWithBall).getX() + 25 && userTeam.get(i).getX() + 20 >= opp.get(playerWithBall).getX() - 5) {
                                                // Change possession to user team
                                                for (int j = 0; j < userTeam.size(); j++) {
                                                    userTeam.get(j).setHasBall(false);
                                                    userTeam.get(j).setInRuck(false);
                                                    userTeam.get(j).setTackled(false);

                                                    opp.get(j).setHasBall(false);
                                                    opp.get(j).setInRuck(false);
                                                    opp.get(j).setTackled(false);
                                                }

                                                userTeam.get(i).setHasBall(true);

                                                // Reset ruck variables
                                                inRuckCount = 0;
                                                oppRuck = 0;
                                                noOneInRuck = 0;
                                                crashCount = 0;
                                                tackled = false;
                                                inFormation = false;
                                                forwardPass = false;
                                                ruckOccur = false;
                                                teamwithball = 0;
                                                playerWithBall = i;

                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (teamwithball == 1) {
                            if (noOneInRuck == 0) {
                                playerDistance = 10000;
                                for (int i = 0; i < opp.size(); i++) {
                                    temp = opp.get(i).getY() - opp.get(playerWithBall).getY();
                                    if (temp == Math.abs(temp) && temp < playerDistance) {
                                        playerDistance = temp;
                                        tempPlayer = i;
                                    }
                                }
                                if (opp.get(tempPlayer).getX() < opp.get(playerWithBall).getX() - 10) {
                                    opp.get(tempPlayer).setX(opp.get(tempPlayer).getX() + opp.get(tempPlayer).getSpeed() / 2);
                                }
                                if (opp.get(tempPlayer).getY() > opp.get(playerWithBall).getY()) {
                                    opp.get(tempPlayer).setY(opp.get(tempPlayer).getY() - opp.get(tempPlayer).getSpeed() / 2);
                                }
                                if (opp.get(tempPlayer).getY() < opp.get(playerWithBall).getY()) {
                                    opp.get(tempPlayer).setY(opp.get(tempPlayer).getY() + opp.get(tempPlayer).getSpeed() / 2);
                                }
                                if ((opp.get(tempPlayer).getY() <= opp.get(playerWithBall).getY() + 25 && opp.get(tempPlayer).getY() + 20 >= opp.get(playerWithBall).getY() - 5)) {
                                    if (opp.get(tempPlayer).getX() <= opp.get(playerWithBall).getX() + 25 && opp.get(tempPlayer).getX() + 20 >= opp.get(playerWithBall).getX() - 5) {
                                        opp.get(tempPlayer).setInRuck(true);
                                        inRuckCount++;
                                    }
                                }
                            }
                            noOneInRuck = 0;

                            if (inRuckCount > 1) {
                                // pass to where it needs to go
                                //set who has ball from the ruck

                                for (int i = 0; i < opp.size(); i++) {
                                    if (i == playerWithBall) {
                                    } else if (opp.get(i).isInRuck()) {
                                        opp.get(playerWithBall).setHasBall(false);
                                        opp.get(i).setHasBall(true);
                                        playerWithBall = i;
                                        break;
                                    }
                                }
                                pass = pass(opp, userTeam);
                                if (crashCount >= maxCrash) {
                                    pass = rand.nextInt(1, 3);
                                    crashCount = 0;
                                }
                                switch (pass) {
                                    case 0:
                                        opp.get(playerWithBall).setX(opp.get(playerWithBall).getX() - opp.get(playerWithBall).getSpeed() / 2);
                                        break;
                                    case 1:
                                        playerDistance = 10000;
                                        temp = 0;
                                        // find player above player with ball
                                        for (int i = 0; i < opp.size(); i++) {
                                            temp = opp.get(i).getY() - opp.get(playerWithBall).getY();
                                            if (!opp.get(i).isTackled()) {
                                                if (!opp.get(i).isInRuck()) {
                                                    if (temp == Math.abs(temp) && temp < playerDistance) {
                                                        playerDistance = temp;
                                                        tempPlayer = i;

                                                    }
                                                }
                                            }
                                        }
                                        opp.get(playerWithBall).setHasBall(false);
                                        opp.get(tempPlayer).setHasBall(true);
                                        if (opp.get(tempPlayer).getX() > opp.get(playerWithBall).getX()) {
                                            forwardPass = true;
                                        }
                                        playerWithBall = tempPlayer;
                                        break;

                                    case 2:
                                        playerDistance = -10000;
                                        temp = 0;
                                        // find player below player with ball
                                        for (int i = 0; i < opp.size(); i++) {
                                            temp = opp.get(i).getY() - opp.get(playerWithBall).getY();
                                            if (!opp.get(i).isTackled()) {
                                                if (!opp.get(i).isInRuck()) {
                                                    if (temp != Math.abs(temp) && temp > playerDistance) {
                                                        playerDistance = temp;
                                                        tempPlayer = i;
                                                    }
                                                }
                                            }
                                        }
                                        opp.get(playerWithBall).setHasBall(false);
                                        opp.get(tempPlayer).setHasBall(true);
                                        if (opp.get(tempPlayer).getX() > opp.get(playerWithBall).getX()) {
                                            forwardPass = true;
                                        }
                                        playerWithBall = tempPlayer;
                                        break;
                                }


                                temp = 0;
                                for (int i = 0; i < opp.size(); i++) {
                                    if (opp.get(i).isInRuck()) {
                                        opp.get(i).setInRuck(false);
                                    }
                                    if (userTeam.get(i).isTackled()) {
                                        userTeam.get(i).setTackled(false);
                                    }
                                    if (opp.get(i).isHasBall()) {
                                        temp++;
                                    }
                                    if (temp == 1) {
                                        tackled = false;
                                    }
                                }
                                inRuckCount = 0;
                                ruckOccur = false;
                                forwardPass = false;
                                oppRuck = 0;
                            }
                        }
                    }
                    else{
                        opp.get(playerWithBall).setX(opp.get(playerWithBall).getX() - opp.get(playerWithBall).getSpeed()/2);
                        for (int i = 0; i < opp.size(); i++) {
                            tempList.add(opp.get(i).getX());
                        }

                        attackFormation(opp, 1);
                        defensiveFormation(opp, userTeam, 0);

                        for (int i = 0; i < opp.size(); i++) {
                            if (opp.get(i).getX() == tempList.get(i)) {
                                formationCount++;
                            }
                        }
                        // check if in formation
                        if (formationCount == 15) {
                            inFormation = true;
                        }
                        formationCount = 0;
                        tempList.clear();
                    }
                }
            }
        }


        // draw players
        for (int i = 0; i<opp.size(); i++){
            sr.setColor(Color.WHITE);
            userTeam.get(i).draw(sr);

            sr.setColor(Color.CYAN);
            opp.get(i).draw(sr);

            if (opp.get(i).isHasBall()){
                sr.setColor(Color.RED);
                opp.get(i).draw(sr);
                sr.setColor(Color.WHITE);
            }
            if (userTeam.get(i).isHasBall()){
                sr.setColor(Color.RED);
                userTeam.get(i).draw(sr);
                sr.setColor(Color.WHITE);
            }
        }
        count++;
    }
    //p1 is the ball carrier and p2 is the defender
    public Boolean tackled (Player p1, Player p2){
        int carryChance = (p1.getStrength()+p1.getSpeed())-p2.getTackling();
        //check if player gets tackled
        if ((p1.getY() +20 <= p2.getY() +20 && p1.getY() +20 >= p2.getY()) || (p1.getY() >= p2.getY() && p1.getY() <= p2.getY() +20)){
            if (p1.getX() <= p2.getX() + 20 && p1.getX() + 20 >= p2.getX() ){
                if (rand.nextInt(0,80) > carryChance) {
                    return true;
                }
            }
        }
        return false;
    }

    public int pass (ArrayList <Player> team, ArrayList <Player> opp){
        // return options = 0, 1, 2; 0 means carry, 1 means pass up the screen, 2 means pass down the screen
        int[] difficulty = new int[15];
        int count = 0;
        int hasBall = 0, distance = 0, lineBreak = 0, bestOption = 0, score=-1, temp = 0;
        for (int i = 0; i<15; i++){
            if (team.get(i).isHasBall()){
                hasBall = i;
                break;
            }
        }

        //get ball carriers score so if it is lowest they can run
        for (int i = 0; i<team.size(); i++){
            if ((team.get(hasBall).getY()+20>opp.get(i).getY()&&team.get(hasBall).getY()<opp.get(i).getY()+20)) {
                lineBreak = team.get(hasBall).getStrength()-opp.get(i).getTackling();
                break;
            }
        }
        score = lineBreak+10;
        bestOption = hasBall;

        //find out best option
        for (int i=0; i<team.size(); i++){
            //find distance
            if (i==hasBall) {
                distance = 10;
            }
            else if (team.get(i).getY()>team.get(hasBall).getY()){
                distance = Math.abs((team.get(hasBall).getY()+20) - (team.get(i).getY()))/2;
            }
            else if (team.get(i).getY()<team.get(hasBall).getY()){
                distance = Math.abs((team.get(hasBall).getY()) - (team.get(i).getY()+20))/2;
            }

            //find the chance of a line break
            for (int j=0; j<team.size(); j++){
                if ((team.get(i).getY()+20>opp.get(j).getY()&&team.get(i).getY()<opp.get(j).getY()+20)) {
                    lineBreak = team.get(i).getStrength()-opp.get(j).getTackling();
                    break;
                }
            }

            //combine the scores
            temp = lineBreak+distance;

            // see if they are better
            if (temp<score){
                bestOption = i;
                score = temp;
            }
        }
        if (team.get(bestOption).getY() > team.get(hasBall).getY()){
            return 1;
        }
        if (team.get(bestOption).getY() < team.get(hasBall).getY()){
            return 2;
        }

        return 0;
    }

    public boolean ruck (Player att, Player tackled){
        // use in ruck count to check if there are 2 players in the ruck already if so then ignore the out of this.
        if ((att.getY() <= tackled.getY() +60 && att.getY() +20 >= tackled.getY()-40)){
            if (att.getX() <= tackled.getX() + 60 && att.getX() + 20 >= tackled.getX()-40 ){
                return true;
            }
        }
        return false;
    }

    public ArrayList <Player> attackFormation (ArrayList <Player> attack, int side) {
        int hasBall = -1;
        int withballID = -1;
        ArrayList <Player> up = new ArrayList<>();
        ArrayList <Player> down = new ArrayList<>();
        Player temp;
        // find player with the ball
        for (int i = 0; i < 15; i++) {
            if (attack.get(i).isHasBall()) {
                hasBall = i;
                withballID = attack.get(i).getId();
                break;
            }
        }
        // increment each player back to be in the correct position
        for (int i = 0; i < 15; i++) {
            //first find if player is on left or right of the ball carrier
            if (attack.get(i).getY() > attack.get(hasBall).getY()) {
                up.add(attack.get(i));
            }
            else {
                down.add(attack.get(i));
            }
        }
        //sort the lists via how close they are to the ball carrier
        for (int i=0; i<up.size(); i++){
            for (int j=0; j<up.size();j++){
                if (Math.abs(attack.get(hasBall).getY()-up.get(i).getY())<Math.abs(attack.get(hasBall).getY()-up.get(j).getY())){
                    temp = up.get(i);
                    up.set(i,up.get(j));
                    up.set(j,temp);
                }
            }
        }
        for (int i=0; i<down.size(); i++){
            for (int j=0; j<down.size();j++){
                if (Math.abs(attack.get(hasBall).getY()-down.get(i).getY())<Math.abs(attack.get(hasBall).getY()-down.get(j).getY())){
                    temp = down.get(i);
                    down.set(i,down.get(j));
                    down.set(j,temp);

                }
            }
        }
        //remove the ball carrier from the lists
        for (int i = 0; i<up.size();i++){
            if(up.get(i).getId()==withballID){
                up.remove(i);
            }
        }
        for (int i = 0; i<down.size();i++){
            if(down.get(i).getId()==withballID){
                down.remove(i);
            }
        }

        up.add(0,attack.get(hasBall));
        down.add(0,attack.get(hasBall));

        // index players back by their speed
        if (side == 0) {
            for (int i = 1; i < up.size(); i++) {
                if (up.get(i).getX()+15 < up.get(i - 1).getX()){
                }
                else if (up.get(i).getX()+20 < up.get(i - 1).getX()){
                    up.get(i).setX(up.get(i).getX()+up.get(i).getSpeed()/2);
                }
                else {
                    up.get(i).setX(up.get(i).getX()-up.get(i).getSpeed()/2);
                }
                if (up.get(i).getX()+20 < up.get(i-1).getX()-15){
                    up.get(i).setX(up.get(i).getX()+up.get(i).getSpeed()/2);
                }

                if (up.get(i).getY()-10 < up.get(i-1).getY()+20){
                    up.get(i).setY(up.get(i).getY()+up.get(i).getSpeed()/2);
                }
            }

            for (int i = 1; i < down.size(); i++) {
                if (down.get(i).getX()+15 < down.get(i - 1).getX()){
                }
                else if (down.get(i).getX()+20 < down.get(i - 1).getX()){
                    down.get(i).setX(down.get(i).getX()+down.get(i).getSpeed()/2);
                }
                else {
                    down.get(i).setX(down.get(i).getX()-down.get(i).getSpeed()/2);
                }
                if (down.get(i).getX()+20 < down.get(i-1).getX()-15){
                    down.get(i).setX(down.get(i).getX()+down.get(i).getSpeed()/2);
                }

                if (down.get(i).getY()+20 > down.get(i-1).getY()-10){
                    down.get(i).setY(down.get(i).getY()-down.get(i).getSpeed()/2);
                }
            }
        }

        if (side == 1) {
            for (int i = 1; i < up.size(); i++) {
                if (up.get(i).getX()-15 > up.get(i - 1).getX()){
                }
                else if (up.get(i).getX()-20 > up.get(i - 1).getX()){
                    up.get(i).setX(up.get(i).getX()-up.get(i).getSpeed()/2);
                }
                else {
                    up.get(i).setX(up.get(i).getX()+up.get(i).getSpeed()/2);
                }
                if (up.get(i).getX()-20 > up.get(i - 1).getX()+15){
                    up.get(i).setX(up.get(i).getX()-up.get(i).getSpeed()/2);
                }

                if (up.get(i).getY()-10 > up.get(i-1).getY()+20){
                    up.get(i).setY(up.get(i).getY()-up.get(i).getSpeed()/2);
                }
            }

            for (int i = 1; i < down.size(); i++) {
                if (down.get(i).getX()-15 > down.get(i - 1).getX()){
                }
                else {
                    down.get(i).setX(down.get(i).getX()+down.get(i).getSpeed()/2);
                }
                if (down.get(i).getX()-20 > down.get(i - 1).getX()+15){
                    down.get(i).setX(down.get(i).getX()-down.get(i).getSpeed()/2);
                }

                if (down.get(i).getY()+20 < down.get(i-1).getY()-10){
                    down.get(i).setY(down.get(i).getY()+down.get(i).getSpeed()/2);
                }
            }
        }
        up.remove(0);
        down.remove(0);

        //update all values
        for (int i = 0; i<attack.size(); i++){
            for (int j=0; j<up.size(); j++){
                if (attack.get(i).getId() == up.get(j).getId()){
                    attack.set(i, up.get(j));
                }
            }
            for (int j=0; j<down.size(); j++){
                if (attack.get(i).getId() == down.get(j).getId()){
                    attack.set(i, down.get(j));
                }
            }
        }

        return attack;
    }

    public ArrayList<Player> defensiveFormation(ArrayList <Player> attack,ArrayList <Player> defense, int side) {
        int forwardX = -1, backwardsX = 100000, ballCarrier=0, withballID, closest = 0, temp = 10000;

        // find most far forward attacker
        for (int i = 0; i<attack.size(); i++){
            if (attack.get(i).getX() > forwardX){
                forwardX = attack.get(i).getX();
            }
            //find furthest back attacker
            if (attack.get(i).getX()<backwardsX){
                backwardsX = attack.get(i).getX();
            }
        }

        //find ball carrier
        for (int i = 0; i < 15; i++) {
            if (attack.get(i).isHasBall()) {
                ballCarrier = i;
                withballID = attack.get(i).getId();
                break;
            }
        }

        //move them to where they need to be
        for (int i = 0; i<defense.size(); i++){
            if (side==0){
                if (defense.get(i).getX() > backwardsX) {
                    defense.get(i).setX(defense.get(i).getX() - defense.get(i).getSpeed() / 2);
                }
                if (defense.get(i).getX() < backwardsX  ){
                    defense.get(i).setX(defense.get(i).getX() + defense.get(i).getSpeed()/2);
                }
            }
            if (side==1){
                if (defense.get(i).getX() < forwardX  ){
                    defense.get(i).setX(defense.get(i).getX() + defense.get(i).getSpeed()/2);

                }
                if (defense.get(i).getX() > forwardX  ){
                    defense.get(i).setX(defense.get(i).getX() - defense.get(i).getSpeed()/2);
                }
            }
        }
        //find player closest to ball carrier
        for (int j=0; j<15; j++){
            if(Math.abs(attack.get(ballCarrier).getY()-defense.get(j).getY())<temp){
                closest=j;
                temp=Math.abs(attack.get(ballCarrier).getY()-defense.get(j).getY());
            }
        }
        if (side==0){
            if (defense.get(closest).getX() >= backwardsX){
                if (defense.get(closest).getY()>attack.get(ballCarrier).getY()){
                    defense.get(closest).setY(defense.get(closest).getY() - 1);
                }
                if (defense.get(closest).getY()<attack.get(ballCarrier).getY()){
                    defense.get(closest).setY(defense.get(closest).getY() + 1);
                }
            }
        }
        if (side == 1) {
            // Move towards the ball carrier on the Y axis
            if (defense.get(closest).getY() > attack.get(ballCarrier).getY()) {
                defense.get(closest).setY(defense.get(closest).getY() - 1);
            }

            if (defense.get(closest).getY() < attack.get(ballCarrier).getY()) {
                defense.get(closest).setY(defense.get(closest).getY() +1);
            }
        }
        return defense;
    }
}
