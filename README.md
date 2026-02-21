## Agent Report Maker
An investigation on how AI agents work. This agent is scheduled to run once an hour on a
cron job. It reads data from a SQL Lite database, and looks at data from the past hour.
An AI agent will review this data, and if there are any irregularities It prints out to a
report text file with either a PASS or an ERROR. 