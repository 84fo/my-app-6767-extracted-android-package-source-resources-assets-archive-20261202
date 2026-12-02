package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p005a4.AbstractC0070e;
import p005a4.C0069d;
import p005a4.C0074i;
import p005a4.C0075j;
import p519w1.C12397b;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.emoji2.text.c */
/* JADX INFO: loaded from: classes.dex */
public class C0670c {

    /* JADX INFO: renamed from: o */
    public static final Object f2859o = new Object();

    /* JADX INFO: renamed from: p */
    public static final Object f2860p = new Object();

    /* JADX INFO: renamed from: q */
    public static volatile C0670c f2861q;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Set<f> f2863b;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final b f2866e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final h f2867f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final j f2868g;

    /* JADX INFO: renamed from: h */
    public final boolean f2869h;

    /* JADX INFO: renamed from: i */
    public final boolean f2870i;

    /* JADX INFO: renamed from: j */
    public final int[] f2871j;

    /* JADX INFO: renamed from: k */
    public final boolean f2872k;

    /* JADX INFO: renamed from: l */
    public final int f2873l;

    /* JADX INFO: renamed from: m */
    public final int f2874m;

    /* JADX INFO: renamed from: n */
    public final e f2875n;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ReadWriteLock f2862a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    public volatile int f2864c = 3;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Handler f2865d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.emoji2.text.c$a */
    public static final class a extends b {

        /* JADX INFO: renamed from: b */
        public volatile C0671d f2876b;

        /* JADX INFO: renamed from: c */
        public volatile C0673f f2877c;

        /* JADX INFO: renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        public class C13980a extends i {
            public C13980a() {
            }

            @Override // androidx.emoji2.text.C0670c.i
            /* JADX INFO: renamed from: a */
            public void mo3492a(Throwable th2) {
                a.this.f2879a.m3521n(th2);
            }

            @Override // androidx.emoji2.text.C0670c.i
            /* JADX INFO: renamed from: b */
            public void mo3493b(@NonNull C0673f c0673f) {
                a.this.m3533d(c0673f);
            }
        }

        public a(C0670c c0670c) {
            super(c0670c);
        }

        @Override // androidx.emoji2.text.C0670c.b
        /* JADX INFO: renamed from: a */
        public void mo3530a() {
            try {
                this.f2879a.f2867f.mo3490a(new C13980a());
            } catch (Throwable th2) {
                this.f2879a.m3521n(th2);
            }
        }

        @Override // androidx.emoji2.text.C0670c.b
        /* JADX INFO: renamed from: b */
        public CharSequence mo3531b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f2876b.m3544h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.C0670c.b
        /* JADX INFO: renamed from: c */
        public void mo3532c(@NonNull EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f2877c.m3573e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f2879a.f2869h);
        }

        /* JADX INFO: renamed from: d */
        public void m3533d(@NonNull C0673f c0673f) {
            if (c0673f == null) {
                this.f2879a.m3521n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f2877c = c0673f;
            C0673f c0673f2 = this.f2877c;
            j jVar = this.f2879a.f2868g;
            e eVar = this.f2879a.f2875n;
            C0670c c0670c = this.f2879a;
            this.f2876b = new C0671d(c0673f2, jVar, eVar, c0670c.f2870i, c0670c.f2871j, C0069d.m155a());
            this.f2879a.m3522o();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C0670c f2879a;

        public b(C0670c c0670c) {
            this.f2879a = c0670c;
        }

        /* JADX INFO: renamed from: a */
        public void mo3530a() {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public CharSequence mo3531b(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo3532c(@NonNull EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final h f2880a;

        /* JADX INFO: renamed from: b */
        public j f2881b;

        /* JADX INFO: renamed from: c */
        public boolean f2882c;

        /* JADX INFO: renamed from: d */
        public boolean f2883d;

        /* JADX INFO: renamed from: e */
        public int[] f2884e;

        /* JADX INFO: renamed from: f */
        public Set<f> f2885f;

        /* JADX INFO: renamed from: g */
        public boolean f2886g;

        /* JADX INFO: renamed from: h */
        public int f2887h = -16711936;

        /* JADX INFO: renamed from: i */
        public int f2888i = 0;

        /* JADX INFO: renamed from: j */
        @NonNull
        public e f2889j = new C0669b();

        public c(@NonNull h hVar) {
            C12778g.m48588h(hVar, "metadataLoader cannot be null.");
            this.f2880a = hVar;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public final h m3534a() {
            return this.f2880a;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public c m3535b(int i10) {
            this.f2888i = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$d */
    public static class d implements j {
        @Override // androidx.emoji2.text.C0670c.j
        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC0070e mo3536a(@NonNull C0074i c0074i) {
            return new C0075j(c0074i);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo3507a(@NonNull CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$f */
    public static abstract class f {
        /* JADX INFO: renamed from: a */
        public void mo1135a(Throwable th2) {
        }

        /* JADX INFO: renamed from: b */
        public void mo1136b() {
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$g */
    public static class g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final List<f> f2890a;

        /* JADX INFO: renamed from: b */
        public final Throwable f2891b;

        /* JADX INFO: renamed from: c */
        public final int f2892c;

        public g(@NonNull f fVar, int i10) {
            this(Arrays.asList((f) C12778g.m48588h(fVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f2890a.size();
            int i10 = 0;
            if (this.f2892c != 1) {
                while (i10 < size) {
                    this.f2890a.get(i10).mo1135a(this.f2891b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    this.f2890a.get(i10).mo1136b();
                    i10++;
                }
            }
        }

        public g(@NonNull Collection<f> collection, int i10) {
            this(collection, i10, null);
        }

        public g(@NonNull Collection<f> collection, int i10, Throwable th2) {
            C12778g.m48588h(collection, "initCallbacks cannot be null");
            this.f2890a = new ArrayList(collection);
            this.f2892c = i10;
            this.f2891b = th2;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo3490a(@NonNull i iVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$i */
    public static abstract class i {
        /* JADX INFO: renamed from: a */
        public abstract void mo3492a(Throwable th2);

        /* JADX INFO: renamed from: b */
        public abstract void mo3493b(@NonNull C0673f c0673f);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$j */
    public interface j {
        @NonNull
        /* JADX INFO: renamed from: a */
        AbstractC0070e mo3536a(@NonNull C0074i c0074i);
    }

    public C0670c(@NonNull c cVar) {
        this.f2869h = cVar.f2882c;
        this.f2870i = cVar.f2883d;
        this.f2871j = cVar.f2884e;
        this.f2872k = cVar.f2886g;
        this.f2873l = cVar.f2887h;
        this.f2867f = cVar.f2880a;
        this.f2874m = cVar.f2888i;
        this.f2875n = cVar.f2889j;
        C12397b c12397b = new C12397b();
        this.f2863b = c12397b;
        j jVar = cVar.f2881b;
        this.f2868g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f2885f;
        if (set != null && !set.isEmpty()) {
            c12397b.addAll(cVar.f2885f);
        }
        this.f2866e = new a(this);
        m3520m();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C0670c m3510c() {
        C0670c c0670c;
        synchronized (f2859o) {
            c0670c = f2861q;
            C12778g.m48590j(c0670c != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c0670c;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3511f(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        return C0671d.m3538b(inputConnection, editable, i10, i11, z10);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3512g(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        return C0671d.m3539c(editable, i10, keyEvent);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public static C0670c m3513h(@NonNull c cVar) {
        C0670c c0670c;
        C0670c c0670c2 = f2861q;
        if (c0670c2 != null) {
            return c0670c2;
        }
        synchronized (f2859o) {
            try {
                c0670c = f2861q;
                if (c0670c == null) {
                    c0670c = new C0670c(cVar);
                    f2861q = c0670c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0670c;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m3514i() {
        return f2861q != null;
    }

    /* JADX INFO: renamed from: d */
    public int m3515d() {
        return this.f2873l;
    }

    /* JADX INFO: renamed from: e */
    public int m3516e() {
        this.f2862a.readLock().lock();
        try {
            return this.f2864c;
        } finally {
            this.f2862a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m3517j() {
        return this.f2872k;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3518k() {
        return m3516e() == 1;
    }

    /* JADX INFO: renamed from: l */
    public void m3519l() {
        C12778g.m48590j(this.f2874m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m3518k()) {
            return;
        }
        this.f2862a.writeLock().lock();
        try {
            if (this.f2864c == 0) {
                this.f2862a.writeLock().unlock();
                return;
            }
            this.f2864c = 0;
            this.f2862a.writeLock().unlock();
            this.f2866e.mo3530a();
        } catch (Throwable th2) {
            this.f2862a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m3520m() {
        this.f2862a.writeLock().lock();
        try {
            if (this.f2874m == 0) {
                this.f2864c = 0;
            }
            this.f2862a.writeLock().unlock();
            if (m3516e() == 0) {
                this.f2866e.mo3530a();
            }
        } catch (Throwable th2) {
            this.f2862a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m3521n(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f2862a.writeLock().lock();
        try {
            this.f2864c = 2;
            arrayList.addAll(this.f2863b);
            this.f2863b.clear();
            this.f2862a.writeLock().unlock();
            this.f2865d.post(new g(arrayList, this.f2864c, th2));
        } catch (Throwable th3) {
            this.f2862a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m3522o() {
        ArrayList arrayList = new ArrayList();
        this.f2862a.writeLock().lock();
        try {
            this.f2864c = 1;
            arrayList.addAll(this.f2863b);
            this.f2863b.clear();
            this.f2862a.writeLock().unlock();
            this.f2865d.post(new g(arrayList, this.f2864c));
        } catch (Throwable th2) {
            this.f2862a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m3523p(CharSequence charSequence) {
        return m3524q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m3524q(CharSequence charSequence, int i10, int i11) {
        return m3525r(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m3525r(CharSequence charSequence, int i10, int i11, int i12) {
        return m3526s(charSequence, i10, i11, i12, 0);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m3526s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        C12778g.m48590j(m3518k(), "Not initialized yet");
        C12778g.m48585e(i10, "start cannot be negative");
        C12778g.m48585e(i11, "end cannot be negative");
        C12778g.m48585e(i12, "maxEmojiCount cannot be negative");
        C12778g.m48582b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C12778g.m48582b(i10 <= charSequence.length(), "start should be < than charSequence length");
        C12778g.m48582b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f2869h : false;
        } else {
            z10 = true;
        }
        return this.f2866e.mo3531b(charSequence, i10, i11, i12, z10);
    }

    /* JADX INFO: renamed from: t */
    public void m3527t(@NonNull f fVar) {
        C12778g.m48588h(fVar, "initCallback cannot be null");
        this.f2862a.writeLock().lock();
        try {
            if (this.f2864c == 1 || this.f2864c == 2) {
                this.f2865d.post(new g(fVar, this.f2864c));
            } else {
                this.f2863b.add(fVar);
            }
        } finally {
            this.f2862a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m3528u(@NonNull f fVar) {
        C12778g.m48588h(fVar, "initCallback cannot be null");
        this.f2862a.writeLock().lock();
        try {
            this.f2863b.remove(fVar);
        } finally {
            this.f2862a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m3529v(@NonNull EditorInfo editorInfo) {
        if (!m3518k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f2866e.mo3532c(editorInfo);
    }
}
