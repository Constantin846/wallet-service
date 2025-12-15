# Wallet service

### Описание

Данный проект создан в учебных целях.

Приложение хранит список счетов с возможностью проводить операции изменения счета.

### Запуск проекта

**<span style="color:orange">Внимание!</span>** Для запуска проекта необходимы git, maven и docker

* Склонируйте репозиторий: git clone https://github.com/Constantin846/wallet-service.git
* Запустите docker до создания исполняемого jar
* Откройте PowerShell или Terminal или CMD
* Перейдите в директорию проекта: cd {your_path}/wallet-service
* Создайте исполняемый jar: mvn package
* Создайте и запустите docker контейнеры: docker-compose -f docker-compose.yml up

### API

Ознакомиться с API можно после запуска приложения по ссылке http://localhost:8080/swagger-ui/index.html



