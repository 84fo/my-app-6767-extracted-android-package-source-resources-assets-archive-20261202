package p274lj;

import android.database.Cursor;
import android.net.Uri;
import bh.C1250b1;
import p079dl.C3873j;
import p248kj.C7171a;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.h */
/* JADX INFO: loaded from: classes2.dex */
public class C7593h extends AbstractC7586a {

    /* JADX INFO: renamed from: lj.h$a */
    public class a extends C7171a {
        public a() {
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[]{"cookie_header", "cookie_value"};
        }

        @Override // p248kj.C7171a, android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            if (i10 == getColumnIndex("cookie_header")) {
                return "Cookie";
            }
            if (i10 == getColumnIndex("cookie_value")) {
                return C3873j.m19806e().mo19809d(C1250b1.m6788g());
            }
            return null;
        }
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: a */
    public Cursor mo31476a(Uri uri) {
        return new a();
    }

    @Override // p274lj.InterfaceC7594i
    /* JADX INFO: renamed from: b */
    public EnumC10048a mo31477b(InterfaceC7594i.a aVar) {
        if (aVar == InterfaceC7594i.a.GET) {
            return EnumC10048a.GetCookie;
        }
        return null;
    }
}
