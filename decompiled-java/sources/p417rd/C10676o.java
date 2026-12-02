package p417rd;

import java.util.Date;

/* JADX INFO: renamed from: rd.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10676o extends AbstractC10666e {

    /* JADX INFO: renamed from: a */
    public final Integer f39690a;

    /* JADX INFO: renamed from: b */
    public final Integer f39691b;

    /* JADX INFO: renamed from: c */
    public final Integer f39692c;

    /* JADX INFO: renamed from: d */
    public final Date f39693d;

    /* JADX INFO: renamed from: e */
    public final String f39694e;

    public /* synthetic */ C10676o(Integer num, Integer num2, Integer num3, Date date, String str, C10675n c10675n) {
        this.f39690a = num;
        this.f39691b = num2;
        this.f39692c = num3;
        this.f39693d = date;
        this.f39694e = str;
    }

    @Override // p417rd.AbstractC10666e
    /* JADX INFO: renamed from: a */
    public final Integer mo42071a() {
        return this.f39691b;
    }

    @Override // p417rd.AbstractC10666e
    /* JADX INFO: renamed from: b */
    public final Integer mo42072b() {
        return this.f39692c;
    }

    @Override // p417rd.AbstractC10666e
    /* JADX INFO: renamed from: d */
    public final String mo42073d() {
        return this.f39694e;
    }

    @Override // p417rd.AbstractC10666e
    /* JADX INFO: renamed from: e */
    public final Date mo42074e() {
        return this.f39693d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10666e) {
            AbstractC10666e abstractC10666e = (AbstractC10666e) obj;
            Integer num = this.f39690a;
            if (num != null ? num.equals(abstractC10666e.mo42075f()) : abstractC10666e.mo42075f() == null) {
                Integer num2 = this.f39691b;
                if (num2 != null ? num2.equals(abstractC10666e.mo42071a()) : abstractC10666e.mo42071a() == null) {
                    Integer num3 = this.f39692c;
                    if (num3 != null ? num3.equals(abstractC10666e.mo42072b()) : abstractC10666e.mo42072b() == null) {
                        Date date = this.f39693d;
                        if (date != null ? date.equals(abstractC10666e.mo42074e()) : abstractC10666e.mo42074e() == null) {
                            String str = this.f39694e;
                            if (str != null ? str.equals(abstractC10666e.mo42073d()) : abstractC10666e.mo42073d() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p417rd.AbstractC10666e
    /* JADX INFO: renamed from: f */
    public final Integer mo42075f() {
        return this.f39690a;
    }

    public final int hashCode() {
        Integer num = this.f39690a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.f39691b;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Integer num3 = this.f39692c;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Date date = this.f39693d;
        int iHashCode4 = (iHashCode3 ^ (date == null ? 0 : date.hashCode())) * 1000003;
        String str = this.f39694e;
        return iHashCode4 ^ (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AgeSignalsResult{userStatus=" + this.f39690a + ", ageLower=" + this.f39691b + ", ageUpper=" + this.f39692c + ", mostRecentApprovalDate=" + String.valueOf(this.f39693d) + ", installId=" + this.f39694e + "}";
    }
}
