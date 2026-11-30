# 自動提交與推送

完成會變更檔案的任務後，執行與變更相關的檢查，並用 `git diff` 核對內容。只暫存本次任務的變更，以簡短訊息說明修改目的並建立 commit。

將 commit 推送到 [HugoerMobile](https://github.com/huang1988pioneer/HugoerMobile) 的同名分支。確認 `origin` 指向此倉庫後，執行 `git push -u origin HEAD`。例行提交與推送無須再次詢問使用者。

推送成功後，回報分支名稱與 commit 短雜湊。若推送失敗，回報錯誤原因並保留本機 commit。
