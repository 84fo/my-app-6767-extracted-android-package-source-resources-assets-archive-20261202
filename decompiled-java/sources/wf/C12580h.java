package wf;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import p477uf.InterfaceC11687a;
import p477uf.InterfaceC11688b;
import tf.C11369c;
import tf.InterfaceC11371e;
import tf.InterfaceC11372f;
import tf.InterfaceC11373g;

/* JADX INFO: renamed from: wf.h */
/* JADX INFO: loaded from: classes2.dex */
public class C12580h {

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, InterfaceC11371e<?>> f45942a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, InterfaceC11373g<?>> f45943b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC11371e<Object> f45944c;

    /* JADX INFO: renamed from: wf.h$a */
    public static final class a implements InterfaceC11688b<a> {

        /* JADX INFO: renamed from: d */
        public static final InterfaceC11371e<Object> f45945d = new InterfaceC11371e() { // from class: wf.g
            @Override // tf.InterfaceC11368b
            public final void encode(Object obj, InterfaceC11372f interfaceC11372f) {
                C12580h.a.m48152a(obj, interfaceC11372f);
            }
        };

        /* JADX INFO: renamed from: a */
        public final Map<Class<?>, InterfaceC11371e<?>> f45946a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final Map<Class<?>, InterfaceC11373g<?>> f45947b = new HashMap();

        /* JADX INFO: renamed from: c */
        public InterfaceC11371e<Object> f45948c = f45945d;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m48152a(Object obj, InterfaceC11372f interfaceC11372f) {
            throw new C11369c("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        /* JADX INFO: renamed from: b */
        public C12580h m48153b() {
            return new C12580h(new HashMap(this.f45946a), new HashMap(this.f45947b), this.f45948c);
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m48154c(@NonNull InterfaceC11687a interfaceC11687a) {
            interfaceC11687a.configure(this);
            return this;
        }

        @Override // p477uf.InterfaceC11688b
        @NonNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public <U> a registerEncoder(@NonNull Class<U> cls, @NonNull InterfaceC11371e<? super U> interfaceC11371e) {
            this.f45946a.put(cls, interfaceC11371e);
            this.f45947b.remove(cls);
            return this;
        }
    }

    public C12580h(Map<Class<?>, InterfaceC11371e<?>> map, Map<Class<?>, InterfaceC11373g<?>> map2, InterfaceC11371e<Object> interfaceC11371e) {
        this.f45942a = map;
        this.f45943b = map2;
        this.f45944c = interfaceC11371e;
    }

    /* JADX INFO: renamed from: a */
    public static a m48149a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public void m48150b(@NonNull Object obj, @NonNull OutputStream outputStream) {
        new C12578f(outputStream, this.f45942a, this.f45943b, this.f45944c).m48146n(obj);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public byte[] m48151c(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m48150b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
