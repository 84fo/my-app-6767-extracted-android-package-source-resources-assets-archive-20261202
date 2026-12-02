package p220jg;

import android.content.Context;
import p335of.C9643c;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;

/* JADX INFO: renamed from: jg.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6882h {

    /* JADX INFO: renamed from: jg.h$a */
    public interface a<T> {
        /* JADX INFO: renamed from: a */
        String mo26837a(T t8);
    }

    /* JADX INFO: renamed from: b */
    public static C9643c<?> m28932b(String str, String str2) {
        return C9643c.m38616l(AbstractC6880f.m28930a(str, str2), AbstractC6880f.class);
    }

    /* JADX INFO: renamed from: c */
    public static C9643c<?> m28933c(final String str, final a<Context> aVar) {
        return C9643c.m38617m(AbstractC6880f.class).m38629b(C9662r.m38697j(Context.class)).m38633f(new InterfaceC9651g() { // from class: jg.g
            @Override // p335of.InterfaceC9651g
            public final Object create(InterfaceC9645d interfaceC9645d) {
                return AbstractC6880f.m28930a(str, aVar.mo26837a((Context) interfaceC9645d.mo38642a(Context.class)));
            }
        }).m38631d();
    }
}
