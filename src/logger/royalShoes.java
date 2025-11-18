/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package logger;

import org.apache.log4j.Logger;


public class royalShoes {
    static Logger log = Logger.getLogger(royalShoes.class.getName()); 
    public static void main(String[] args) {  
        log.trace("this is a test Trace");
        log.debug("this is a test Debug");
        log.info("this is a test INFO");
        log.warn("this is a test Warn");
        log.error("this is a test Error");
        log.fatal("this is a test Fatal");
    }
}