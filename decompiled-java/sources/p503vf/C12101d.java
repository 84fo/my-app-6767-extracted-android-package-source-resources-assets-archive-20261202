package p503vf;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p477uf.InterfaceC11687a;
import p477uf.InterfaceC11688b;
import tf.C11369c;
import tf.InterfaceC11367a;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;
import tf.InterfaceC11374h;

/* JADX INFO: renamed from: vf.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12101d implements InterfaceC11688b<C12101d> {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC11371e<Object> f44144e = new InterfaceC11371e() { // from class: vf.a
        @Override // tf.InterfaceC11368b
        public final void encode(Object obj, InterfaceC11372f interfaceC11372f) {
            C12101d.m46652b(obj, interfaceC11372f);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final InterfaceC11373g<String> f44145f = new InterfaceC11373g() { // from class: vf.b
        @Override // tf.InterfaceC11368b
        public final void encode(Object obj, InterfaceC11374h interfaceC11374h) {
            interfaceC11374h.add((String) obj);
        }
    };

    /* JADX INFO: renamed from: g */
    public static final InterfaceC11373g<Boolean> f44146g = new InterfaceC11373g() { // from class: vf.c
        @Override // tf.InterfaceC11368b
        public final void encode(Object obj, InterfaceC11374h interfaceC11374h) {
            interfaceC11374h.add(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h */
    public static final b f44147h = new b(null);

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, InterfaceC11371e<?>> f44148a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, InterfaceC11373g<?>> f44149b = new HashMap();

    /* JADX INFO: renamed from: c */
    public InterfaceC11371e<Object> f44150c = f44144e;

    /* JADX INFO: renamed from: d */
    public boolean f44151d = false;

    /* JADX INFO: renamed from: vf.d$a */
    public class a implements InterfaceC11367a {
        public a() {
        }

        @Override // tf.InterfaceC11367a
        /* JADX INFO: renamed from: a */
        public void mo44443a(@NonNull Object obj, @NonNull Writer writer) {
            C12102e c12102e = new C12102e(writer, C12101d.this.f44148a, C12101d.this.f44149b, C12101d.this.f44150c, C12101d.this.f44151d);
            c12102e.m46666c(obj, false);
            c12102e.m46674k();
        }

        @Override // tf.InterfaceC11367a
        /* JADX INFO: renamed from: b */
        public String mo44444b(@NonNull Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                mo44443a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: renamed from: vf.d$b */
    public static final class b implements InterfaceC11373g<Date> {

        /* JADX INFO: renamed from: a */
        public static final DateFormat f44153a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f44153a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // tf.InterfaceC11368b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(@NonNull Date date, @NonNull InterfaceC11374h interfaceC11374h) {
            interfaceC11374h.add(f44153a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public C12101d() {
        m46662l(String.class, f44145f);
        m46662l(Boolean.class, f44146g);
        m46662l(Date.class, f44147h);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m46652b(Object obj, InterfaceC11372f interfaceC11372f) {
        throw new C11369c("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public InterfaceC11367a m46658h() {
        return new a();
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C12101d m46659i(@NonNull InterfaceC11687a interfaceC11687a) {
        interfaceC11687a.configure(this);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C12101d m46660j(boolean z10) {
        this.f44151d = z10;
        return this;
    }

    @Override // p477uf.InterfaceC11688b
    @NonNull
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <T> C12101d registerEncoder(@NonNull Class<T> cls, @NonNull InterfaceC11371e<? super T> interfaceC11371e) {
        this.f44148a.put(cls, interfaceC11371e);
        this.f44149b.remove(cls);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public <T> C12101d m46662l(@NonNull Class<T> cls, @NonNull InterfaceC11373g<? super T> interfaceC11373g) {
        this.f44149b.put(cls, interfaceC11373g);
        this.f44148a.remove(cls);
        return this;
    }
}
