# hound 🐶
Hound は、情報収集と正確な GPS 座標の取得のためのシンプルで軽量なツールです
![image](https://user-images.githubusercontent.com/42796435/229538253-e0a9c811-60e4-4294-bd3b-8eb7621b51f5.png)

# Hound とは?
<p>Hound は、PHP サーバーを使ってターゲットデバイスの正確な GPS 座標をリモートで取得できるツールで、システムや ISP に関する基本情報も取得できます。このツールは情報収集に非常に役立ちます。ターゲットデバイスから次の情報を取得できます</p>
<ul>
  <li>経度</li>
  <li>緯度</li>
  <li>デバイスのモデル</li>
  <li>オペレーティングシステム</li>
  <li>CPU コア数</li>
  <li>画面の解像度</li>
  <li>ユーザーエージェント</li>
  <li>パブリック IP アドレス</li>
  <li>ブラウザ名</li>
  <li>ISP 情報</li>
</ul>

## 特徴
  <p>このツールは、以下のような幅広い機能を提供します:</p>
    <ul>
  <li>正確な GPS 位置情報の取得</li>
  <li>自動データ収集</li>
   <li>使いやすいインターフェース</li>
</ul>

## このツールのテスト済み環境 :
<ul>
  <li>Kali Linux</li>
  <li>Windows(WSL)</li>
  <li>Termux</li>
  <li>MacOS</li>
  <li>Ubuntu</li>
  <li>Parrot Sec OS</li>
</ul>

## インストールと必要要件
<p>このツールは、ウェブサーバーとして PHP を、cloudflare のダウンロードと展開のために wget と unzip を必要とします。まず、ターミナルで次のコマンドを実行してください</p>

```
apt-get -y install php unzip git wget
```

## インストール (Kali Linux/Termux):

```
git clone https://github.com/techchipnet/hound
cd hound
bash hound.sh
```
## 変更履歴:
バージョン: 0.2: Ngrok を削除し、cloudflared トンネルに更新

### 動画デモ
[![Hound Demo](https://img.youtube.com/vi/IiJRyVmITgI/0.jpg)](https://www.youtube.com/watch?v=IiJRyVmITgI)

### その他の動画は <a href="http://youtube.com/techchipnet">TechChip YouTube チャンネル</a> を購読してください
<p>Hound はペネトレーションテストを支援するために作られたものであり、悪用や違法な目的については一切の責任を負いません。</p>
クレジット - チャットボットテンプレート : Masud Rana