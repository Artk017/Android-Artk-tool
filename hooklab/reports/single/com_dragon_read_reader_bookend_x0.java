package com.dragon.read.reader.bookend;

import com.bytedance.covode.number.Covode;
import com.dragon.read.base.util.ListUtils;
import com.dragon.read.base.util.LogWrapper;
import com.dragon.read.reader.model.SaaSBookInfo;
import com.dragon.read.reader.ui.ReaderActivity;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.InterceptPageData;
import java.util.List;

/* JADX INFO: loaded from: D:\download\Artk Projects\Android Artk tool\hooklab\reports\fanqie_dex\classes7.dex */
public final class x0 implements s08.b {
    public final ReaderActivity a;
    public NewBookEndLine b;

    static {
        Covode.recordClassIndex(653362);
    }

    public x0(ReaderActivity readerActivity) {
        this.a = readerActivity;
    }

    public final void a(s08.d dVar) throws Exception {
        String chapterName;
        s08.b.a aVar = dVar.a;
        dVar.a();
        if (ov6.p0.a(this.a).e.d()) {
            return;
        }
        ov6.p0.a(this.a).e.getClass();
        SaaSBookInfo saaSBookInfoC = com.dragon.read.reader.utils.p.c(aVar.a.getBookProviderProxy());
        boolean z = false;
        if (saaSBookInfoC != null && com.dragon.read.reader.utils.h2.e(String.valueOf(saaSBookInfoC.tomatoBookStatus))) {
            LogWrapper.info("BookEndProcessor", "书籍全面下架，跳过末章独立书末插入", new Object[0]);
            return;
        }
        if (com.dragon.read.reader.utils.p.d(aVar.a.getBookProviderProxy())) {
            LogWrapper.info("BookEndProcessor", "位于最后一章，目录信息还在加载.停止加载书末页数据", new Object[0]);
            z = true;
        }
        if (z) {
            return;
        }
        ReaderClient readerClient = aVar.a;
        List list = aVar.c;
        if (!list.isEmpty()) {
            String chapterId = aVar.b.getChapterId();
            String chapterName2 = aVar.b.getChapterName();
            if (readerClient.getCatalogProvider().getIndex(chapterId) == readerClient.getCatalogProvider().Q() - 1) {
                w0 currentPageData = readerClient.getFrameController().getCurrentPageData();
                if (currentPageData instanceof w0) {
                    ((InterceptPageData) currentPageData).a = (IDragonPage) list.get(list.size() - 1);
                    list.add(currentPageData);
                    return;
                }
                ChapterItem chapterItemO = readerClient.getCatalogProvider().o(chapterId);
                if (chapterItemO != null) {
                    chapterName = chapterItemO.getChapterName();
                } else {
                    chapterName = "";
                }
                String str = chapterName;
                String str2 = readerClient.getBookProviderProxy().bookId;
                if (this.b == null) {
                    this.b = new NewBookEndLine(this.a, readerClient, str2, chapterId, str);
                }
                list.add(new w0(chapterId, chapterName2, (IDragonPage) ListUtils.getLast(list), this.b));
            }
        }
    }
}
