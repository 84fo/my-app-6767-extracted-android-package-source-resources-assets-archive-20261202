package p591yf;

import ag.InterfaceC0177b;
import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p173hf.C6187e;
import p220jg.InterfaceC6883i;
import p293mf.InterfaceC8055a;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9662r;
import p335of.C9668x;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p457tb.C11296m;
import p467u2.C11593p;

/* JADX INFO: renamed from: yf.f */
/* JADX INFO: loaded from: classes2.dex */
public class C13249f implements InterfaceC13252i, InterfaceC13253j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0177b<C13259p> f48525a;

    /* JADX INFO: renamed from: b */
    public final Context f48526b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0177b<InterfaceC6883i> f48527c;

    /* JADX INFO: renamed from: d */
    public final Set<InterfaceC13250g> f48528d;

    /* JADX INFO: renamed from: e */
    public final Executor f48529e;

    public C13249f(final Context context, final String str, Set<InterfaceC13250g> set, InterfaceC0177b<InterfaceC6883i> interfaceC0177b, Executor executor) {
        this(new C9668x(new InterfaceC0177b() { // from class: yf.e
            @Override // ag.InterfaceC0177b
            public final Object get() {
                return C13249f.m50661d(context, str);
            }
        }), set, executor, interfaceC0177b, context);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m50660c(C13249f c13249f) {
        String string;
        synchronized (c13249f) {
            try {
                C13259p c13259p = c13249f.f48525a.get();
                List<AbstractC13260q> listM50678g = c13259p.m50678g();
                c13259p.m50677f();
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < listM50678g.size(); i10++) {
                    AbstractC13260q abstractC13260q = listM50678g.get(i10);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", abstractC13260q.mo50659c());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC13260q.mo50658b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C13259p m50661d(Context context, String str) {
        return new C13259p(context, str);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C13249f m50662e(C9648e0 c9648e0, InterfaceC9645d interfaceC9645d) {
        return new C13249f((Context) interfaceC9645d.mo38642a(Context.class), ((C6187e) interfaceC9645d.mo38642a(C6187e.class)).m26826o(), (Set<InterfaceC13250g>) interfaceC9645d.m38644c(InterfaceC13250g.class), (InterfaceC0177b<InterfaceC6883i>) interfaceC9645d.mo38645d(InterfaceC6883i.class), (Executor) interfaceC9645d.mo38647f(c9648e0));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Void m50663f(C13249f c13249f) {
        synchronized (c13249f) {
            c13249f.f48525a.get().m50686o(System.currentTimeMillis(), c13249f.f48527c.get().mo28926a());
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static C9643c<C13249f> m50664g() {
        final C9648e0 c9648e0M38653a = C9648e0.m38653a(InterfaceC8055a.class, Executor.class);
        return C9643c.m38613d(C13249f.class, InterfaceC13252i.class, InterfaceC13253j.class).m38629b(C9662r.m38697j(Context.class)).m38629b(C9662r.m38697j(C6187e.class)).m38629b(C9662r.m38700m(InterfaceC13250g.class)).m38629b(C9662r.m38699l(InterfaceC6883i.class)).m38629b(C9662r.m38698k(c9648e0M38653a)).m38633f(new InterfaceC9651g() { // from class: yf.d
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return C13249f.m50662e(c9648e0M38653a, interfaceC9645d);
            }
        }).m38631d();
    }

    @Override // p591yf.InterfaceC13252i
    /* JADX INFO: renamed from: a */
    public Task<String> mo50665a() {
        return !C11593p.m45006a(this.f48526b) ? C11296m.m44272f(BuildConfig.FLAVOR) : C11296m.m44269c(this.f48529e, new Callable() { // from class: yf.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C13249f.m50660c(this.f48521a);
            }
        });
    }

    @Override // p591yf.InterfaceC13253j
    @NonNull
    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC13253j.a mo50666b(@NonNull String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C13259p c13259p = this.f48525a.get();
        if (!c13259p.m50684m(jCurrentTimeMillis)) {
            return InterfaceC13253j.a.NONE;
        }
        c13259p.m50682k();
        return InterfaceC13253j.a.GLOBAL;
    }

    /* JADX INFO: renamed from: h */
    public Task<Void> m50667h() {
        if (this.f48528d.size() > 0 && C11593p.m45006a(this.f48526b)) {
            return C11296m.m44269c(this.f48529e, new Callable() { // from class: yf.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C13249f.m50663f(this.f48520a);
                }
            });
        }
        return C11296m.m44272f(null);
    }

    public C13249f(InterfaceC0177b<C13259p> interfaceC0177b, Set<InterfaceC13250g> set, Executor executor, InterfaceC0177b<InterfaceC6883i> interfaceC0177b2, Context context) {
        this.f48525a = interfaceC0177b;
        this.f48528d = set;
        this.f48529e = executor;
        this.f48527c = interfaceC0177b2;
        this.f48526b = context;
    }
}
