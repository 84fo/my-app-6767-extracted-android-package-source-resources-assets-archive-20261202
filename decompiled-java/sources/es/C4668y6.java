package es;

import aq.InterfaceC0892b;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import gs.InterfaceC5999c;
import hn.C6249w;
import java.util.Map;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: es.y6 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4668y6 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> f18855a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<InterfaceC5999c> f18856b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C6249w> f18857c;

    public C4668y6(InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i, InterfaceC12702i<InterfaceC5999c> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3) {
        this.f18855a = interfaceC12702i;
        this.f18856b = interfaceC12702i2;
        this.f18857c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C4668y6 m22231a(InterfaceC12702i<AbstractC5477d<InterfaceC0892b>> interfaceC12702i, InterfaceC12702i<InterfaceC5999c> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3) {
        return new C4668y6(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C4660x6 m22232c(AbstractC5477d<InterfaceC0892b> abstractC5477d, InterfaceC5999c interfaceC5999c, C6249w c6249w, String str, String str2, String str3, String str4, Map<String, ? extends ComponentParam> map) {
        return new C4660x6(abstractC5477d, interfaceC5999c, c6249w, str, str2, str3, str4, map);
    }

    /* JADX INFO: renamed from: b */
    public C4660x6 m22233b(String str, String str2, String str3, String str4, Map<String, ? extends ComponentParam> map) {
        return m22232c(this.f18855a.get(), this.f18856b.get(), this.f18857c.get(), str, str2, str3, str4, map);
    }
}
