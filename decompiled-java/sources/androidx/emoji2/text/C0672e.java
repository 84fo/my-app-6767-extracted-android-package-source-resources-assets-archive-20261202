package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0358r;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p005a4.C0067b;
import p467u2.C11592o;
import p495v2.C11969e;
import p495v2.C11971g;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.emoji2.text.e */
/* JADX INFO: loaded from: classes.dex */
public class C0672e extends C0670c.c {

    /* JADX INFO: renamed from: k */
    public static final a f2909k = new a();

    /* JADX INFO: renamed from: androidx.emoji2.text.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public Typeface m3561a(@NonNull Context context, @NonNull C11971g.b bVar) {
            return C11971g.m46424a(context, null, new C11971g.b[]{bVar});
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public C11971g.a m3562b(@NonNull Context context, @NonNull C11969e c11969e) {
            return C11971g.m46425b(context, null, c11969e);
        }

        /* JADX INFO: renamed from: c */
        public void m3563c(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$b */
    public static class b implements C0670c.h {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final Context f2910a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final C11969e f2911b;

        /* JADX INFO: renamed from: c */
        @NonNull
        public final a f2912c;

        /* JADX INFO: renamed from: d */
        @NonNull
        public final Object f2913d = new Object();

        /* JADX INFO: renamed from: e */
        public Handler f2914e;

        /* JADX INFO: renamed from: f */
        public Executor f2915f;

        /* JADX INFO: renamed from: g */
        public ThreadPoolExecutor f2916g;

        /* JADX INFO: renamed from: h */
        public C0670c.i f2917h;

        /* JADX INFO: renamed from: i */
        public ContentObserver f2918i;

        /* JADX INFO: renamed from: j */
        public Runnable f2919j;

        public b(@NonNull Context context, @NonNull C11969e c11969e, @NonNull a aVar) {
            C12778g.m48588h(context, "Context cannot be null");
            C12778g.m48588h(c11969e, "FontRequest cannot be null");
            this.f2910a = context.getApplicationContext();
            this.f2911b = c11969e;
            this.f2912c = aVar;
        }

        @Override // androidx.emoji2.text.C0670c.h
        /* JADX INFO: renamed from: a */
        public void mo3490a(@NonNull C0670c.i iVar) {
            C12778g.m48588h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f2913d) {
                this.f2917h = iVar;
            }
            m3566d();
        }

        /* JADX INFO: renamed from: b */
        public final void m3564b() {
            synchronized (this.f2913d) {
                try {
                    this.f2917h = null;
                    ContentObserver contentObserver = this.f2918i;
                    if (contentObserver != null) {
                        this.f2912c.m3563c(this.f2910a, contentObserver);
                        this.f2918i = null;
                    }
                    Handler handler = this.f2914e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f2919j);
                    }
                    this.f2914e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f2916g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f2915f = null;
                    this.f2916g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m3565c() {
            synchronized (this.f2913d) {
                try {
                    if (this.f2917h == null) {
                        return;
                    }
                    try {
                        C11971g.b bVarM3567e = m3567e();
                        int iM46434b = bVarM3567e.m46434b();
                        if (iM46434b == 2) {
                            synchronized (this.f2913d) {
                            }
                        }
                        if (iM46434b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM46434b + ")");
                        }
                        try {
                            C11592o.m45002a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM3561a = this.f2912c.m3561a(this.f2910a, bVarM3567e);
                            ByteBuffer byteBufferM2033e = C0358r.m2033e(this.f2910a, null, bVarM3567e.m46437e());
                            if (byteBufferM2033e == null || typefaceM3561a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C0673f c0673fM3569b = C0673f.m3569b(typefaceM3561a, byteBufferM2033e);
                            C11592o.m45003b();
                            synchronized (this.f2913d) {
                                try {
                                    C0670c.i iVar = this.f2917h;
                                    if (iVar != null) {
                                        iVar.mo3493b(c0673fM3569b);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            m3564b();
                        } catch (Throwable th3) {
                            C11592o.m45003b();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.f2913d) {
                            try {
                                C0670c.i iVar2 = this.f2917h;
                                if (iVar2 != null) {
                                    iVar2.mo3492a(th4);
                                }
                                m3564b();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m3566d() {
            synchronized (this.f2913d) {
                try {
                    if (this.f2917h == null) {
                        return;
                    }
                    if (this.f2915f == null) {
                        ThreadPoolExecutor threadPoolExecutorM152b = C0067b.m152b("emojiCompat");
                        this.f2916g = threadPoolExecutorM152b;
                        this.f2915f = threadPoolExecutorM152b;
                    }
                    this.f2915f.execute(new Runnable() { // from class: a4.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f149a.m3565c();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final C11971g.b m3567e() {
            try {
                C11971g.a aVarM3562b = this.f2912c.m3562b(this.f2910a, this.f2911b);
                if (aVarM3562b.m46431e() == 0) {
                    C11971g.b[] bVarArrM46429c = aVarM3562b.m46429c();
                    if (bVarArrM46429c == null || bVarArrM46429c.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrM46429c[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarM3562b.m46431e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m3568f(@NonNull Executor executor) {
            synchronized (this.f2913d) {
                this.f2915f = executor;
            }
        }
    }

    public C0672e(@NonNull Context context, @NonNull C11969e c11969e) {
        super(new b(context, c11969e, f2909k));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C0672e m3560c(@NonNull Executor executor) {
        ((b) m3534a()).m3568f(executor);
        return this;
    }
}
