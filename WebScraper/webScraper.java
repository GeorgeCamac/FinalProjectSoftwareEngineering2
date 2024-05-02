package com.FifaDatabase.Project1;

import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

public class webScraper {
    public static void main(String[] args) {

        java.lang.String url = "https://www.fifaindex.com/players/";
        boolean isConnected = true;
        int i = 1;
        database d1 = new database();
        
    while (isConnected == true)
        try {
            final Document document = Jsoup.connect(url).timeout(10 * 100000).get();
            for (Element row : document.select("table.table.table-striped.table-players tr")){
                
                Element tdElementPosition = row.select("td:nth-of-type(5)").first();
                Element tdElementRating = row.select("td:nth-of-type(3)").first();
                Element tdElementTeam = row.select("td:nth-of-type(7)").first();
                String name = "";
                String rating = "";
                String position = "";
                String team = "";

                // collecting names
                if(row.select("td:nth-of-type(4)").text().equals(""))
                    continue;
                else{
                    String tempName = row.select("td:nth-of-type(4)").text();
                    for(int j = 0; j < tempName.length();j++){
                        if(tempName.charAt(j) == '\'')
                        j++;
                        name = name + tempName.charAt(j);
                    }
                    System.out.print(name);
                }
                // collecting rating
                if (tdElementRating != null) {
                    Element firstLink = tdElementRating.select("span").first();
                    
                    if (firstLink != null) {
                        rating = firstLink.text();
                        System.out.print("rating: " + rating);
                    }
                }
                // collecting positions
                if (tdElementPosition != null) {
                    Element firstLink = tdElementPosition.select("a").first();
                    
                    if (firstLink != null && firstLink.hasAttr("title")) {
                        position = firstLink.attr("title");
                        System.out.print(" position: " + position);
                    } 
                }
                // collecting team
                if (tdElementTeam != null) {
                    Element firstLink = tdElementTeam.select("a").first();
                    
                    if (firstLink != null && firstLink.hasAttr("title")) {
                        final String Fifateam = firstLink.attr("title");
                        for(int j = 0; j < Fifateam.length() - 8;j++){
                            if(Fifateam.charAt(j) == '\'')
                            j++;
                            team = team + Fifateam.charAt(j);
                        }
                        System.out.println(" team: " + team);
                    } 
                }
                
            //    d1.addToPlayers(name, team, position, rating);
                
        }
            i++;
            url = ("https://www.fifaindex.com/players/?page=" + String.valueOf(i));
        }
        catch (HttpStatusException e) {
            System.err.println("HTTP error fetching URL at page " + i + ": " + e.getStatusCode());
            if (e.getStatusCode() == 404) {
                System.err.println("Page not found, skipping...");
                continue; // Skip this page
            }
        }
        catch (Exception ex){
            ex.printStackTrace();
            isConnected = false;
    }
}
}
