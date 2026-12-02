package p029b9;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import p268l9.AbstractC7486g;
import p268l9.C7480a;

/* JADX INFO: renamed from: b9.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1143b extends AbstractC7486g<C7480a.d.c> {

    /* JADX INFO: renamed from: k */
    public static final C7480a.g f4810k;

    /* JADX INFO: renamed from: l */
    public static final C7480a.a f4811l;

    /* JADX INFO: renamed from: m */
    public static final C7480a f4812m;

    static {
        C7480a.g gVar = new C7480a.g();
        f4810k = gVar;
        C1144c c1144c = new C1144c();
        f4811l = c1144c;
        f4812m = new C7480a("SmsRetriever.API", c1144c, gVar);
    }

    public AbstractC1143b(@NonNull Context context) {
        super(context, (C7480a<C7480a.d.c>) f4812m, C7480a.d.f28683Oo, AbstractC7486g.a.f28713c);
    }

    @NonNull
    /* JADX INFO: renamed from: P */
    public abstract Task<Void> mo443P();
}
