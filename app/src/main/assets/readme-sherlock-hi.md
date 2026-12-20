<p align="center">
  <br>
  <a href="https://sherlockproject.xyz/" target="_blank"><img src="images/sherlock-logo.png" alt="sherlock"/></a>
  <br>
  <span>यूज़रनेम (username) के आधार पर <a href="https://sherlockproject.xyz/sites">400+ सोशल नेटवर्क्स</a> में सोशल मीडिया अकाउंट्स का शिकार करें</span>
  <br>
</p>

<p align="center">
  <a href="https://sherlockproject.xyz/installation">इंस्टॉलेशन</a>
  &nbsp;&nbsp;&nbsp;•&nbsp;&nbsp;&nbsp;
  <a href="https://sherlockproject.xyz/usage">उपयोग</a>
  &nbsp;&nbsp;&nbsp;•&nbsp;&nbsp;&nbsp;
  <a href="https://sherlockproject.xyz/contribute">योगदान</a>
</p>

<p align="center">
<img width="70%" height="70%" src="images/demo.png" alt="demo"/>
</p>


## इंस्टॉलेशन

<div align="center">
  <a href="https://sponsors.sherlockproject.xyz/go/readme-1"><img src="https://sponsors.sherlockproject.xyz/banner/readme-1" width="100%"></a>
</div>

<div align="center">
<a href="https://sponsors.sherlockproject.xyz/go/readme-2"><img src="https://sponsors.sherlockproject.xyz/banner/readme-2" width="49.8%"></a>&#8202;&#8202;<a href="https://sponsors.sherlockproject.xyz/go/readme-3"><img src="https://sponsors.sherlockproject.xyz/banner/readme-3" width="49.8%"></a>
</div>

<br>

> [!WARNING]  
> ParrotOS और Ubuntu 24.04 के पैकेज, जो किसी थर्ड पार्टी द्वारा मेंटेन किए जाते हैं, __टूटे हुए (broken)__ प्रतीत होते हैं।  
> इन सिस्टमों के उपयोगकर्ताओं को [`uv`](https://docs.astral.sh/uv/)/`pipx`/`pip` या Docker का उपयोग करना चाहिए।

| विधि | नोट्स |
| - | - |
| `pipx install sherlock-project` | `pipx` की जगह `pip` या [`uv`](https://docs.astral.sh/uv/) का उपयोग किया जा सकता है |
| `docker run -it --rm sherlock/sherlock` |
| `dnf install sherlock-project` | |

Debian (>= 13), Ubuntu (>= 22.10), Homebrew, Kali, और BlackArch के लिए समुदाय द्वारा मेंटेन किए गए पैकेज उपलब्ध हैं। इन पैकेजों को Sherlock Project द्वारा सीधे समर्थित या मेंटेन नहीं किया जाता।

सभी वैकल्पिक इंस्टॉलेशन विधियाँ [यहाँ](https://sherlockproject.xyz/installation) देखें।

## सामान्य उपयोग

केवल एक उपयोगकर्ता को खोजने के लिए:
```bash
sherlock user123
```

एक से अधिक उपयोगकर्ताओं को खोजने के लिए:
```bash
sherlock user1 user2 user3
```

मिले हुए अकाउंट्स संबंधित यूज़रनेम के साथ एक अलग टेक्स्ट फ़ाइल में सहेजे जाएँगे (जैसे ```user123.txt```)।

```console
$ sherlock --help
usage: sherlock [-h] [--version] [--verbose] [--folderoutput FOLDEROUTPUT] [--output OUTPUT] [--csv] [--xlsx] [--site SITE_NAME] [--proxy PROXY_URL] [--dump-response]
                [--json JSON_FILE] [--timeout TIMEOUT] [--print-all] [--print-found] [--no-color] [--browse] [--local] [--nsfw] [--txt] [--ignore-exclusions]
                USERNAMES [USERNAMES ...]

Sherlock: Find Usernames Across Social Networks (Version 0.16.0)

positional arguments:
  USERNAMES             One or more usernames to check with social networks. Check similar usernames using {?} (replace to '_', '-', '.').

options:
  -h, --help            show this help message and exit
  --version             Display version information and dependencies.
  --verbose, -v, -d, --debug
                        Display extra debugging information and metrics.
  --folderoutput FOLDEROUTPUT, -fo FOLDEROUTPUT
                        If using multiple usernames, the output of the results will be saved to this folder.
  --output OUTPUT, -o OUTPUT
                        If using single username, the output of the result will be saved to this file.
  --csv                 Create Comma-Separated Values (CSV) File.
  --xlsx                Create the standard file for the modern Microsoft Excel spreadsheet (xlsx).
  --site SITE_NAME      Limit analysis to just the listed sites. Add multiple options to specify more than one site.
  --proxy PROXY_URL, -p PROXY_URL
                        Make requests over a proxy. e.g. socks5://127.0.0.1:1080
  --dump-response       Dump the HTTP response to stdout for targeted debugging.
  --json JSON_FILE, -j JSON_FILE
                        Load data from a JSON file or an online, valid, JSON file. Upstream PR numbers also accepted.
  --timeout TIMEOUT     Time (in seconds) to wait for response to requests (Default: 60)
  --print-all           Output sites where the username was not found.
  --print-found         Output sites where the username was found (also if exported as file).
  --no-color            Don't color terminal output
  --browse, -b          Browse to all results on default browser.
  --local, -l           Force the use of the local data.json file.
  --nsfw                Include checking of NSFW sites from default list.
  --txt                 Enable creation of a txt file
  --ignore-exclusions   Ignore upstream exclusions (may return more false positives)
```

## श्रेय (Credits)

Sherlock में योगदान देने वाले हर व्यक्ति को धन्यवाद! ❤️

<a href="https://github.com/sherlock-project/sherlock/graphs/contributors">
  <img src="https://contrib.rocks/image?&columns=25&max=10000&&repo=sherlock-project/sherlock" alt="contributors"/>
</a>

## स्टार हिस्ट्री (Star History)

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=sherlock-project/sherlock&type=Date&theme=dark" />
  <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=sherlock-project/sherlock&type=Date" />
  <img alt="Sherlock Project Star History Chart" src="https://api.star-history.com/svg?repos=sherlock-project/sherlock&type=Date" />
</picture>

## लाइसेंस (License)

MIT © Sherlock Project<br/>
निर्माता - [Siddharth Dushantha](https://github.com/sdushantha)

<!-- Reference Links -->

[ext_pypi]: https://pypi.org/project/sherlock-project/
[ext_brew]: https://formulae.brew.sh/formula/sherlock