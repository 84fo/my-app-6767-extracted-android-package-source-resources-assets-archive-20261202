package p356p3;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: renamed from: p3.b */
/* JADX INFO: loaded from: classes.dex */
public class C9889b extends Filter {

    /* JADX INFO: renamed from: a */
    public a f37174a;

    /* JADX INFO: renamed from: p3.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo39460a(Cursor cursor);

        /* JADX INFO: renamed from: b */
        Cursor mo39468b(CharSequence charSequence);

        /* JADX INFO: renamed from: c */
        Cursor mo39461c();

        CharSequence convertToString(Cursor cursor);
    }

    public C9889b(a aVar) {
        this.f37174a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f37174a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo39468b = this.f37174a.mo39468b(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo39468b != null) {
            filterResults.count = cursorMo39468b.getCount();
            filterResults.values = cursorMo39468b;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo39461c = this.f37174a.mo39461c();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo39461c) {
            return;
        }
        this.f37174a.mo39460a((Cursor) obj);
    }
}
