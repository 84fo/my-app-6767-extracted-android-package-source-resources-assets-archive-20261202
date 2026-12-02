package pk;

import android.content.Context;
import android.text.style.ClickableSpan;

/* JADX INFO: renamed from: pk.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10058a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public String f37821a;

    /* JADX INFO: renamed from: b */
    public Context f37822b;

    /* JADX INFO: renamed from: c */
    public String f37823c;

    /* JADX INFO: renamed from: d */
    public int f37824d;

    /* JADX INFO: renamed from: e */
    public int f37825e;

    public AbstractC10058a(String str, Context context, String str2, int i10, int i11) {
        this.f37822b = context;
        this.f37821a = str;
        this.f37823c = str2;
        this.f37824d = i10;
        this.f37825e = i11;
    }

    /* JADX INFO: renamed from: a */
    public String m40149a() {
        return this.f37823c;
    }

    /* JADX INFO: renamed from: b */
    public int m40150b() {
        return this.f37825e;
    }

    /* JADX INFO: renamed from: c */
    public int m40151c() {
        return this.f37824d;
    }
}
