package p274lj;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import ph.EnumC10048a;

/* JADX INFO: renamed from: lj.i */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7594i {

    /* JADX INFO: renamed from: lj.i$a */
    public enum a {
        GET,
        POST
    }

    /* JADX INFO: renamed from: a */
    Cursor mo31476a(Uri uri);

    /* JADX INFO: renamed from: b */
    EnumC10048a mo31477b(a aVar);

    /* JADX INFO: renamed from: c */
    void mo31473c(Uri uri, ContentValues contentValues);
}
