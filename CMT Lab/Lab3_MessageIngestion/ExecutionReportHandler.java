import quickfix.Message;
import quickfix.field.ClOrdID;
import quickfix.field.ExecType;
import quickfix.field.OrdStatus;
import quickfix.field.MsgType;
import quickfix.field.Side;
import quickfix.field.Symbol;
import quickfix.field.OrderQty;
import quickfix.field.Price;

public class ExecutionReportHandler {

    public static Message buildExecutionReport(OrderPOJO order, boolean valid) {
        Message execReport = new Message();
        execReport.getHeader().setField(new MsgType("8")); // Execution Report

        execReport.setField(new ClOrdID(order.getOrderId()));
        execReport.setField(new Symbol(order.getSymbol()));
        execReport.setField(new Side(order.getSide()));
        execReport.setField(new OrderQty(order.getQuantity()));
        execReport.setField(new Price(order.getPrice()));

        if (valid) {
            execReport.setField(new ExecType(ExecType.NEW));
            execReport.setField(new OrdStatus(OrdStatus.NEW));
        } else {
            execReport.setField(new ExecType(ExecType.REJECTED));
            execReport.setField(new OrdStatus(OrdStatus.REJECTED));
        }

        return execReport;
    }
}
