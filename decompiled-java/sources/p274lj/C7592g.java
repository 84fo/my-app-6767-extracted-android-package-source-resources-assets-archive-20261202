package p274lj;

import android.database.Cursor;
import android.net.Uri;
import p248kj.C7171a;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.g */
/* JADX INFO: loaded from: classes2.dex */
public class C7592g extends AbstractC7586a {
    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        return new C7171a();
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetPing;
        }
        return null;
    }
}
