package ao;

/* JADX INFO: renamed from: ao.a */
/* JADX INFO: loaded from: classes3.dex */
public class C0849a {

    /* JADX INFO: renamed from: b */
    public int f3923b = 0;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f3922a = new StringBuilder();

    /* JADX INFO: renamed from: a */
    public void m5148a(CharSequence charSequence) {
        if (this.f3923b != 0) {
            this.f3922a.append('\n');
        }
        this.f3922a.append(charSequence);
        this.f3923b++;
    }

    /* JADX INFO: renamed from: b */
    public String m5149b() {
        return this.f3922a.toString();
    }
}
