package br.gov.ms.imasul.siriema.util;

import org.apache.log4j.Logger;

import javax.inject.Named;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;

@Named
public class LoggerUtil implements Serializable{
    protected static Logger logger = Logger.getRootLogger();

    public void printErrorLog(Exception e) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.error(stack.toString());
    }

    public void printErrorLog(Exception e, String msg) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.error(msg + "\n" + stack.toString());
    }

    public void printInfoLog(Exception e) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.info(stack.toString());
    }

    public void printInfoLog(Exception e, String msg) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.info(msg + "\n" + stack.toString());
    }

    public void printWarningLog(Exception e) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.warn(stack.toString());
    }

    public void printWarningLog(Exception e, String msg) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.warn(msg + "\n" + stack.toString());
    }

    public void printDebugLog(Exception e) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.debug(stack.toString());
    }

    public void printDebugLog(Exception e, String msg) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.debug(msg + "\n" + stack.toString());
    }

    public void printFatalLog(Exception e) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.fatal(stack.toString());
    }

    public void printFatalLog(Exception e, String msg) {
        StringWriter stack = new StringWriter();
        e.printStackTrace(new PrintWriter(stack));
        logger.fatal(msg + "\n" + stack.toString());
    }
}
