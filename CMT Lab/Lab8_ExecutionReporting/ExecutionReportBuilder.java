import quickfix.Message;
import quickfix.field.*;

public class ExecutionReportBuilder {

    public static Message buildTradeReport(String execId, Order order, int tradedQty, double tradePrice) {
        Message execReport = new Message();
        execReport.getHeader().setField(new MsgType("8")); // Execution Report

        execReport.setField(new ExecID(execId));
        execReport.setField(new ClOrdID(order.getOrderId()));
        execReport.setField(new Symbol(order.getSymbol()));
        execReport.setField(new Side(order.getSide()));
        execReport.setField(new OrderQty(order.getQuantity()));
        execReport.setField(new LastShares(tradedQty));
        execReport.setField(new LastPx(tradePrice));
        execReport.setField(new ExecType(ExecType.TRADE));
        execReport.setField(new OrdStatus(OrdStatus.FILLED));

        return execReport;
    }
}
