package pro1.reports.report5.reportDataModel;

public class ExamStats {
    public int realizedExamsCount;
    public Object[] reservedRooms;

    public ExamStats(int realizedExamsCount, Object[] teacherIds) {
        this.reservedRooms = teacherIds;
        this.realizedExamsCount = realizedExamsCount;
    }
}